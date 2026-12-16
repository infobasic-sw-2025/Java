# Lab — REST API con Javalin

## Esercizio 1 — Hello API

Creare un progetto Javalin con una sola rotta:

- `GET /hello` restituisce il testo `"Ciao dal server!"`

Avviare il server e verificare con il browser o curl.

---

## Esercizio 2 — Saluto personalizzato

Aggiungere una rotta che usa un path parameter:

- `GET /hello/{nome}` restituisce `"Ciao, Mario!"` (dove Mario è il nome passato nell'URL)

---

## Esercizio 3 — JSON statico

Creare una classe `Prodotto` con i campi `id`, `nome`, `prezzo`.
Aggiungere una rotta:

- `GET /prodotto` restituisce un oggetto `Prodotto` in formato JSON

---

## Esercizio 4 — Lista di prodotti

Creare una lista di 3-4 prodotti in memoria.
Aggiungere le rotte:

- `GET /prodotti` restituisce la lista completa in JSON
- `GET /prodotti/{id}` restituisce il prodotto con l'id specificato, oppure 404

---

## Esercizio 5 — CRUD Prodotti

Completare il CRUD aggiungendo:

- `POST /prodotti` crea un nuovo prodotto dal body JSON (rispondere 201)
- `PUT /prodotti/{id}` aggiorna un prodotto esistente (rispondere 200 o 404)
- `DELETE /prodotti/{id}` cancella un prodotto (rispondere 204 o 404)

---

## Esercizio 6 — Validazione

Modificare la rotta POST per validare i dati in ingresso:

- Se il nome è vuoto o nullo, rispondere 400 con messaggio di errore
- Se il prezzo è negativo o zero, rispondere 400 con messaggio di errore

---

## Esercizio 7 — Architettura a strati

Riorganizzare il progetto dell'esercizio 5 con la struttura:

```
model/Prodotto.java
dao/ProdottoDao.java           (interfaccia)
dao/ProdottoDaoMemory.java     (implementazione)
controller/ProdottoController.java
App.java
```

Il controller deve ricevere il DAO nel costruttore.

---

## Esercizio 8 — Gestione libri

Creare da zero un'API REST per gestire una libreria:

- Classe `Libro` con campi: `id`, `titolo`, `autore`, `annoPubblicazione`
- CRUD completo: GET (lista), GET (singolo), POST, PUT, DELETE
- Validazione: titolo e autore obbligatori
- Architettura a strati (model, dao, controller)

---

## Esercizio 9 — Filtro con query string

Aggiungere alla rotta `GET /libri` un filtro opzionale per autore:

- `GET /libri?autore=Calvino` restituisce solo i libri di Calvino
- `GET /libri` (senza query) restituisce tutti i libri

Usare `ctx.queryParam("autore")` per leggere il parametro.

---

## Esercizio 10 — Frontend + Backend

Creare una pagina HTML con JavaScript che:

1. Chiama `GET /libri` al caricamento e mostra la lista in una tabella
2. Ha un form per aggiungere un nuovo libro (chiama `POST /libri`)
3. Ha un pulsante per cancellare ogni libro (chiama `DELETE /libri/{id}`)

Assicurarsi che il CORS sia abilitato nel server Javalin.
