# 70.10 JDBC — Esercizi di laboratorio

Un negozio di informatica tiene il magazzino su un foglio di calcolo e vuole passare a un gestionale. Lo useranno la cassa, il titolare dal suo ufficio e, più avanti, il sito web implementato da un fornitore esterno che si aspetta API esposte tramite protocollo HTTP REST. I dati sono già in un database: i prodotti, con prezzo e pezzi disponibili, e le vendite (in allegato gli script SQL).

**Per partire:** creare in pgAdmin il database `negozio` ed eseguire al suo interno `negozio.sql`. Le API si devono testare con Postman.

**Architettura:** il software deve essere costruito secondo il pattern MVC, usando il pattern DAO per l'accesso ai dati.

**Gli endpoint concordati con il fornitore esterno:**

| Es. | Richiesta | A che cosa serve |
|---|---|---|
| 1 | `GET /stato` | sapere se il gestionale è collegato al database |
| 2 | `GET /prodotti` | l'elenco dei prodotti |
| 2 | `GET /prodotti/1` | la scheda di un prodotto |
| 3 | `GET /inventario` | quanti prodotti ci sono e quanto valgono |
| 3 | `GET /inventario/da-riordinare` | i prodotti che stanno per finire |
| 4 | `GET /prodotti?nome=mouse` | cercare per nome |
| 4 | `GET /prodotti?min=20&max=50` | cercare per fascia di prezzo |
| 5 | `GET /catalogo?pagina=1` | sfogliare il catalogo |
| 6 | `POST /prodotti` | inserire un prodotto |
| 6 | `PUT /prodotti/3/prezzo` | cambiare un prezzo |
| 6 | `DELETE /prodotti/12` | togliere un prodotto |
| 7 | `POST /vendite` | registrare una vendita |
| 8 | `GET /vendite` | il registro delle vendite |

## Il dominio

Il file `negozio.xlsx` è il foglio di calcolo usato finora dal negozio e contiene gli stessi dati di `negozio.sql`: un foglio per l'anagrafica dei prodotti e uno per le vendite.

**Prodotto**: un articolo in vendita, identificato da un id assegnato dal sistema.

| Campo | Descrizione | Vincoli |
|---|---|---|
| `id` | identificativo, stampato anche sull'etichetta | generato dal database |
| `nome` | nome commerciale | obbligatorio, univoco |
| `descrizione` | caratteristiche tecniche principali | facoltativa |
| `categoria` | reparto: Periferiche, Video, Audio, Rete, … | obbligatoria |
| `prezzo` | prezzo unitario in euro, IVA inclusa | obbligatorio, maggiore di zero |
| `quantita` | pezzi disponibili in magazzino | zero o più |

| id | nome | descrizione | categoria | prezzo | quantita |
|---|---|---|---|---|---|
| 1 | Tastiera | Tastiera meccanica USB, layout italiano | Periferiche | 29.99 | 50 |
| 3 | Monitor | Monitor 27 pollici QHD, HDMI e DisplayPort | Video | 249.99 | 30 |
| 12 | Hub USB | Hub USB-C con 4 porte USB 3.0 | Cavi e adattatori | 24.50 | 0 |

**Vendita**: l'uscita dal magazzino di uno o più pezzi dello stesso prodotto, in una certa data. Un prodotto può comparire in più vendite.

| id | data | prodotto | quantita |
|---|---|---|---|
| 1 | 18/12/2026 | Tastiera | 2 |
| 2 | 18/12/2026 | Mouse | 3 |

Tutti gli esempi che seguono si riferiscono ai dati iniziali.

## Esercizi

### Esercizio 1: Gestione persistenza

Collegare il gestionale al database ed esporre un endpoint di diagnostica. Se la connessione riesce, la risposta riporta il nome del database, altrimenti lo stato è 503 con la causa, per esempio database non raggiungibile o password errata.

### Esercizio 2: Anagrafica prodotti

Esporre l'elenco completo dei prodotti e il dettaglio di un singolo prodotto a partire dal suo id. Se il prodotto non esiste, la risposta è 404.

`GET /prodotti/1` → 200

```json
{ "id": 1, "nome": "Tastiera", "descrizione": "Tastiera meccanica USB, layout italiano", "categoria": "Periferiche", "prezzo": 29.99, "quantita": 50 }
```

### Esercizio 3: Situazione di magazzino

Esporre un riepilogo con il numero di prodotti e il valore totale della merce, e l'elenco dei prodotti in sottoscorta, cioè con meno di 20 pezzi, a partire da quelli con meno disponibilità.

`GET /inventario` → 200

```json
{ "prodotti": 12, "valore": 25001.45 }
```

In sottoscorta risultano Hub USB, Stampante, Microfono e SSD.

### Esercizio 4: Ricerca prodotti

Consentire la ricerca per nome, anche parziale e senza distinguere tra maiuscole e minuscole, e per fascia di prezzo, estremi inclusi. Una ricerca senza risultati restituisce un elenco vuoto.

| Richiesta | Prodotti restituiti |
|---|---|
| `GET /prodotti?nome=mouse` | Mouse, Tappetino per mouse |
| `GET /prodotti?nome=d'antenna` | Cavo d'antenna |
| `GET /prodotti?min=20&max=50` | Hub USB, Tastiera, Webcam, Cuffie |

### Esercizio 5: Paginazione del catalogo

Il sito web mostra il catalogo in pagine da 5 prodotti. La risposta contiene i prodotti della pagina richiesta, il suo numero e il totale delle pagine. Con i dati iniziali le pagine sono 3, e l'ultima contiene Router e Hub USB.

### Esercizio 6: Gestione dell'anagrafica

Consentire l'inserimento di un prodotto, la modifica del prezzo e l'eliminazione, nel rispetto dei vincoli del dominio. Un prodotto con vendite registrate non si può eliminare, perché lo storico serve alla contabilità.

`POST /prodotti` → 201, con il prodotto registrato e il suo id

```json
{ "nome": "Altoparlante", "descrizione": "Altoparlante Bluetooth portatile, 10 W", "categoria": "Audio", "prezzo": 34.90, "quantita": 40 }
```

| Caso | Stato |
|---|---|
| Dati mancanti o prezzo non valido | 400 |
| Prodotto inesistente | 404 |
| Nome già presente, prodotto con vendite | 409 |

### Esercizio 7: Registrazione vendita

Registrare una vendita con la data corrente e scalare i pezzi dal magazzino. Le due operazioni riescono o falliscono insieme, e non si possono vendere più pezzi di quelli disponibili.

`POST /vendite` → 201

```json
{ "prodottoId": 1, "quantita": 10 }
```

Le tastiere passano da 50 a 40. Una successiva richiesta di 200 pezzi riceve un 409 e la disponibilità resta 40.

### Esercizio 8: Storico vendite e gestione degli errori

Esporre lo storico delle vendite, dalla più recente, con il nome del prodotto. Verificare poi che ogni endpoint risponda alle richieste errate con lo stato corretto e un messaggio comprensibile, senza dettagli tecnici, anche quando il database non è disponibile.

## Progetto facoltativo

Vigili Urbani: il gestionale delle multe di un comando di polizia locale, da progettare partendo dalla richiesta del cliente. La traccia viene consegnata a parte.
