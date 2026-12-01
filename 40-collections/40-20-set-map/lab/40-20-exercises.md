# 40.20 Set e Map — Esercizi di laboratorio

Per tutti gli esercizi: si dichiara l'interfaccia e si crea l'implementazione, `Set<String> x = new HashSet<>();`, `Map<String, Integer> m = new TreeMap<>();`. Gli import servono: `java.util.Set`, `java.util.Map` e le classi che si usano (`HashSet`, `LinkedHashSet`, `TreeSet`, `HashMap`, `LinkedHashMap`, `TreeMap`, `List`, `ArrayList`, `Iterator`, `Objects`).

L'ordine di `HashSet` e `HashMap` non è garantito: quando un output atteso mostra uno di questi, sul proprio computer l'ordine può essere diverso.

## Livello 1 — Set

### Esercizio 1: Album di figurine

Le figurine trovate nelle bustine sono in un array:

```java
int[] bustine = { 12, 7, 33, 7, 1, 12, 50, 21, 7, 45 };
```

Nel main creare un `Set<Integer> album = new TreeSet<>()` (un `TreeSet` tiene i numeri in ordine crescente) e una `List<Integer> doppie`, poi:
1. scorrere le bustine e aggiungere ogni numero all'album con `add`; se `add` restituisce `false` la figurina è doppia e va nella lista `doppie`
2. stampare l'album, il numero di figurine diverse (`size`) e le doppie
3. controllare con `contains` se ci sono la 33 e la 40
4. scambio con un amico: si riceve la 40 (stampare il valore restituito da `add`) e si dà una 7 doppia (`doppie.remove(Integer.valueOf(7))`)
5. la 50 si è strappata: toglierla con `remove(50)` e stampare il valore restituito; provare anche `remove(99)`
6. stampare l'album e quante figurine mancano per completarlo (l'album ne ha 50)
7. svuotare l'album con `clear()` e stampare l'album e `isEmpty()`

Output atteso:

```
Album: [1, 7, 12, 21, 33, 45, 50]
Figurine diverse: 7
Doppie: [7, 12, 7]
C'è la 33? true
C'è la 40? false
Scambio: la 40 è nuova? true
Doppie dopo lo scambio: [12, 7]
Tolta la 50? true
Tolta la 99? false
Album: [1, 7, 12, 21, 33, 40, 45]
Mancano 43 figurine su 50
Dopo clear: [], vuoto? true
```

Le doppie sono in una `List` e l'album in un `Set`: perché non si può fare il contrario?

---

### Esercizio 2: Iscrizioni al torneo

Alcuni ragazzi si sono iscritti al torneo di ping pong più di una volta:

```java
String[] iscrizioni = { "Marco", "Giulia", "Luca", "Anna", "Giulia", "Sofia", "Luca", "Elena" };
```

1. Inserire ogni nome in tre set: un `HashSet`, un `LinkedHashSet` e un `TreeSet`. Dichiarare il secondo come `LinkedHashSet<String> perArrivo` e il terzo come `TreeSet<String> alfabetico`: servono i loro metodi di Java 21.
2. Stampare i tre set, il numero di iscrizioni e il numero di iscritti.
3. Con `getFirst` e `getLast` stampare il primo e l'ultimo arrivato (`perArrivo`) e il primo e l'ultimo in ordine alfabetico (`alfabetico`).
4. Stampare gli iscritti dall'ultimo arrivato al primo con `reversed()`.
5. Luca si ritira: toglierlo dai tre set e stampare le tre dimensioni.
6. Stampare gli iscritti in ordine alfabetico, numerati da 1. Un set non ha indice: serve un contatore.

Output atteso (la riga dell'`HashSet` può avere un ordine diverso):

```
HashSet:       [Marco, Luca, Giulia, Sofia, Anna, Elena]
LinkedHashSet: [Marco, Giulia, Luca, Anna, Sofia, Elena]
TreeSet:       [Anna, Elena, Giulia, Luca, Marco, Sofia]
Iscrizioni: 8, iscritti: 6
Primo arrivato: Marco, ultimo: Elena
Primo in ordine alfabetico: Anna, ultimo: Sofia
Dall'ultimo arrivato: [Elena, Sofia, Anna, Luca, Giulia, Marco]
Dopo il ritiro di Luca: 5 5 5
1. Anna
2. Elena
3. Giulia
4. Marco
5. Sofia
```

Che cosa succede se si dichiara `Set<String> perArrivo = new LinkedHashSet<>();` e poi si chiama `perArrivo.getFirst()`? Perché?

---

### Esercizio 3: Lista della spesa

Tre persone hanno scritto sulla stessa lista della spesa:

```java
List<String> spesa = new ArrayList<>(List.of("latte", "pane", "uova", "latte", "mele", "pane", "caffè", "latte"));
```

1. Stampare la lista.
2. Togliere i doppioni senza cambiare l'ordine: creare un `LinkedHashSet` dalla lista e poi una nuova `ArrayList` dal set. Stampare la lista senza doppioni e quanti doppioni sono stati tolti.
3. Stampare i prodotti in ordine alfabetico creando un `TreeSet` dalla lista.
4. In dispensa ci sono già alcuni prodotti, che non cambiano:
   ```java
   Set<String> dispensa = Set.of("pane", "caffè", "sale");
   ```
   Creare una lista `daComprare` con i prodotti della lista senza doppioni che non sono in dispensa (`contains`) e stamparla.
5. Provare `dispensa.add("zucchero")` e leggere l'errore, poi provare a creare `Set.of("sale", "olio", "sale")`. Le prime righe sono:
   ```
   Exception in thread "main" java.lang.UnsupportedOperationException
   Exception in thread "main" java.lang.IllegalArgumentException: duplicate element: sale
   ```
   Commentare le due righe e andare avanti.
6. Creare una copia modificabile della dispensa in un `TreeSet`, aggiungere `zucchero`, stamparla e stampare quanti prodotti ha ancora `dispensa`.

Output atteso:

```
Spesa: [latte, pane, uova, latte, mele, pane, caffè, latte]
Senza doppioni: [latte, pane, uova, mele, caffè]
Tolti 3 doppioni
In ordine alfabetico: [caffè, latte, mele, pane, uova]
Da comprare: [latte, uova, mele]
Nuova dispensa: [caffè, pane, sale, zucchero]
Dispensa di Set.of: 3 prodotti
```

Perché per togliere i doppioni si usa un `LinkedHashSet` e non un `HashSet`?

---

## Livello 2 — Map

### Esercizio 4: Rubrica

Creare una `LinkedHashMap<String, String> rubrica` (nome → numero) con questi contatti, inseriti in quest'ordine:

```
Marco  340 1112223
Anna   333 4445556
Luca   0541 778899
Giulia 347 9990001
```

Poi:
1. stampare la rubrica con `println`
2. Marco cambia numero: con `put("Marco", "348 5556667")` salvare il valore restituito e stampare il vecchio e il nuovo numero
3. aggiungere Sofia (`0541 123456`) stampando il valore restituito da `put`
4. stampare il numero di Anna con `get`, poi quello di Paolo prima con `get` e poi con `getOrDefault(..., "non in rubrica")`
5. controllare con `containsKey` se c'è Luca e con `containsValue` se qualcuno ha il numero `333 4445556`
6. togliere Luca con `remove`, stampare il numero tolto e il numero di contatti
7. stampare i contatti scorrendo `entrySet()` (`Map.Entry<String, String>`)
8. contare i numeri fissi (quelli che iniziano con `0`) scorrendo `values()`
9. con il metodo di Java 21 `firstEntry()` stampare il primo contatto inserito
10. copiare la rubrica in una `TreeMap<String, String>` (`new TreeMap<>(rubrica)`), stamparne le chiavi con `keySet()` e il primo e l'ultimo nome con `firstEntry()` e `lastEntry()`

Output atteso:

```
Rubrica: {Marco=340 1112223, Anna=333 4445556, Luca=0541 778899, Giulia=347 9990001}
Marco aveva 340 1112223, ora ha 348 5556667
Numero precedente di Sofia: null
Anna: 333 4445556
Paolo: null
Paolo: non in rubrica
C'è Luca? true
Qualcuno ha 333 4445556? true
Tolto Luca, numero 0541 778899
Contatti: 4
  Marco: 348 5556667
  Anna: 333 4445556
  Giulia: 347 9990001
  Sofia: 0541 123456
Numeri fissi: 1
Primo inserito: Marco=348 5556667
Nomi in ordine: [Anna, Giulia, Marco, Sofia]
Primo in ordine: Anna
Ultimo in ordine: Sofia
```

Marco ha cambiato numero dopo che erano stati inseriti gli altri: perché è ancora il primo inserito?

---

### Esercizio 5: Conta le parole

```java
String testo = "Il gatto dorme sul divano e il cane dorme sotto il tavolo e il gatto sogna il cane";
```

1. Portare il testo in minuscolo e dividerlo in parole con `split(" ")`.
2. Contare quante volte compare ogni parola in una `Map<String, Integer>` creata con `TreeMap`, usando lo schema `conteggio.put(p, conteggio.getOrDefault(p, 0) + 1)`. Contare le stesse parole anche in una `LinkedHashMap`.
3. Stampare il numero di parole e di parole diverse, poi ogni parola con il suo conteggio scorrendo `entrySet()`.
4. Stampare la `LinkedHashMap` con `println`.
5. Con un solo giro su `entrySet()` trovare la parola più frequente (a parità vince la prima trovata) e la lista delle parole che compaiono una volta sola.
6. Contare quante parole ci sono per ogni lunghezza in una `Map<Integer, Integer>` creata con `TreeMap` e stamparla.

Output atteso:

```
Parole: 18, diverse: 10
  cane: 2
  divano: 1
  dorme: 2
  e: 2
  gatto: 2
  il: 5
  sogna: 1
  sotto: 1
  sul: 1
  tavolo: 1
In ordine di comparsa: {il=5, gatto=2, dorme=2, sul=1, divano=1, e=2, cane=2, sotto=1, tavolo=1, sogna=1}
Più frequente: il (5 volte)
Una volta sola: [divano, sogna, sotto, sul, tavolo]
Parole per lunghezza: {1=2, 2=5, 3=1, 4=2, 5=6, 6=2}
```

Che cosa succede se si scrive `conteggio.put(p, conteggio.get(p) + 1)`? E perché senza `toLowerCase()` le parole diverse sarebbero 11?

---

### Esercizio 6: Capitali

Le capitali conosciute dal programma sono in una mappa fissa, con le chiavi in minuscolo:

```java
Map<String, String> capitali = Map.of(
        "italia", "Roma",
        "francia", "Parigi",
        "spagna", "Madrid",
        "germania", "Berlino",
        "portogallo", "Lisbona",
        "grecia", "Atene",
        "austria", "Vienna");
```

Scrivere un programma che legge con `Scanner` il nome di una nazione per riga, finché non si scrive `fine` (maiuscole o minuscole):
- una riga vuota stampa `Nazione vuota, riprova`
- se la nazione è nella mappa (cercando la chiave in minuscolo) si stampa la capitale, scrivendo la nazione come l'ha scritta l'utente, e si aggiunge la chiave a un `Set<String> trovate` (`TreeSet`)
- altrimenti si stampa `Non conosco <nazione>` e la si aggiunge a un `Set<String> sconosciute` (`LinkedHashSet`)

Alla fine stampare le nazioni trovate (con il loro numero), le sconosciute e le nazioni della mappa che nessuno ha cercato, in ordine alfabetico.

Esempio di esecuzione:

```
Nazione (fine per terminare): Italia
La capitale di Italia è Roma
Nazione (fine per terminare): GRECIA
La capitale di GRECIA è Atene
Nazione (fine per terminare): 
Nazione vuota, riprova
Nazione (fine per terminare): Svizzera
Non conosco Svizzera
Nazione (fine per terminare): italia
La capitale di italia è Roma
Nazione (fine per terminare): fine
Trovate (2): [grecia, italia]
Sconosciute: [Svizzera]
Non cercate: [austria, francia, germania, portogallo, spagna]
```

Se si scrive subito `fine`:

```
Nazione (fine per terminare): fine
Trovate (0): []
Sconosciute: []
Non cercate: [austria, francia, germania, grecia, italia, portogallo, spagna]
```

Italia è stata cercata due volte: perché tra le trovate compare una volta sola? Che cosa succede se nel programma si scrive `capitali.put("svizzera", "Berna")`?

---

## Livello 3 — equals e hashCode

### Esercizio 7: Posti al cinema

Un posto al cinema è identificato da fila e numero. Scrivere tre versioni della stessa classe, tutte con i campi `fila` (char) e `numero` (int), il costruttore e `toString()` nel formato `F7`:
- `PostoSenzaMetodi`: nient'altro
- `PostoSoloEquals`: ridefinisce solo `equals`, scritto con `instanceof` e pattern matching (`o instanceof PostoSoloEquals p && ...`)
- `Posto`: ridefinisce `equals` nello stesso modo e `hashCode` con `Objects.hash(fila, numero)`

Nel `Main` scrivere il metodo statico

```java
static void prova(String titolo, Object primo, Object doppione, Object altro, Object cercato)
```

che stampa il titolo, il risultato di `primo.equals(doppione)` e se i due hanno lo stesso `hashCode`; poi mette `primo`, `doppione` e `altro` in un `Set<Object>` (`HashSet`) e `primo` e `altro` in una `List<Object>`, stampa la dimensione del set e se il set e la lista contengono `cercato`.

Chiamare `prova` con ognuna delle tre classi, passando i posti F7, F7, F8 e F7 (quattro oggetti creati con `new`). Infine stampare l'`hashCode` di due `Posto` F7.

Output atteso:

```
--- senza equals e hashCode ---
primo.equals(doppione)? false
Stesso hashCode? false
Posti nel set: 3
Il set contiene F7? false
La lista contiene F7? false
--- solo equals ---
primo.equals(doppione)? true
Stesso hashCode? false
Posti nel set: 3
Il set contiene F7? false
La lista contiene F7? true
--- equals e hashCode ---
primo.equals(doppione)? true
Stesso hashCode? true
Posti nel set: 2
Il set contiene F7? true
La lista contiene F7? true
hashCode di F7: 3138 e 3138
```

Perché con la sola `equals` la lista trova il posto e il set no? Quale regola del contratto tra `equals` e `hashCode` viola `PostoSoloEquals`? Provare a compilare con `javac -Xlint:all *.java` e leggere l'avviso.

---

### Esercizio 8: Battaglia navale

Creare la classe `Casella` con `riga` (char) e `colonna` (int):
- un costruttore con i due campi e un secondo costruttore che riceve un testo come `"B3"` e chiama il primo con `this(testo.charAt(0), Integer.parseInt(testo.substring(1)))`
- `equals` con `instanceof` e pattern matching, `hashCode` con `Objects.hash`
- `toString()` nel formato `B3`

Nel main creare la flotta in una `Map<Casella, String>` (`HashMap`): la chiave è la casella, il valore è la nave che la occupa.

```
B2, B3, B4  incrociatore
D1          sottomarino
E4, E5      cacciatorpediniere
```

Poi sparare questi colpi, in ordine:

```java
String[] tiri = { "B3", "A1", "D1", "B3", "B2", "E5", "B4", "C2" };
```

Per ogni tiro creare una `Casella` nuova e:
- se è già nel `Set<Casella> sparati` (`add` restituisce `false`) stampare `già sparato`
- altrimenti, se è nella flotta, toglierla con `remove` (che restituisce il nome della nave): se la flotta contiene ancora quella nave (`containsValue`) stampare `colpito`, altrimenti `colpito e affondato`
- altrimenti stampare `acqua`

Alla fine stampare i tiri, le caselle diverse, i colpi a segno, le caselle ancora da colpire e le navi a galla in ordine alfabetico (un `TreeSet` creato da `values()`).

Output atteso:

```
Caselle occupate: 6
B3: colpito (incrociatore)
A1: acqua
D1: colpito e affondato (sottomarino)
B3: già sparato
B2: colpito (incrociatore)
E5: colpito (cacciatorpediniere)
B4: colpito e affondato (incrociatore)
C2: acqua
Tiri: 8, caselle diverse: 7, a segno: 5
Caselle ancora da colpire: 1
Navi a galla: [cacciatorpediniere]
```

Che cosa stamperebbe il programma se `Casella` non avesse `equals` e `hashCode`?

---

### Esercizio 9: Trova l'errore

Ogni frammento sta dentro un `main`, con gli import di `java.util`. Per ogni frammento dire:
- se **non compila** (errore del compilatore), se **compila ma si ferma** a runtime (eccezione) oppure se **funziona ma fa un'altra cosa**
- perché
- come si corregge

**Frammento 1**
```java
Set<String> sigle = new HashSet<>();
sigle.add("TO");
System.out.println(sigle.get(0));
```

**Frammento 2**
```java
Map<String, Integer> eta = new HashMap<>();
eta.put("Anna", 16);
for (String nome : eta) {
    System.out.println(nome);
}
```

**Frammento 3**
```java
Set<String> colori = Set.of("rosso", "verde", "rosso");
System.out.println(colori);
```

**Frammento 4**
```java
Map<String, Integer> voti = Map.of("Anna", 8, "Luca", 7);
voti.put("Sara", 9);
```

**Frammento 5**
```java
Map<String, Integer> giacenze = new HashMap<>();
giacenze.put("penne", 40);
int quaderni = giacenze.get("quaderni");
System.out.println(quaderni);
```

**Frammento 6** (togliere i numeri pari)
```java
Set<Integer> numeri = new TreeSet<>(Set.of(1, 2, 3, 4, 5, 6));
for (int n : numeri) {
    if (n % 2 == 0) {
        numeri.remove(n);
    }
}
System.out.println(numeri);
```

**Frammento 7** (due tessere con lo stesso numero sono la stessa tessera)
```java
class Tessera {
    private int numero;
    public Tessera(int numero) { this.numero = numero; }
    public boolean equals(Tessera t) { return numero == t.numero; }
    @Override
    public int hashCode() { return Objects.hash(numero); }
}

// nel main
Set<Tessera> tessere = new HashSet<>();
tessere.add(new Tessera(105));
tessere.add(new Tessera(105));
System.out.println(tessere.size());
```

Dopo aver risposto, verificare ogni frammento. La prima riga dei messaggi che si ottengono è una di queste:

```
error: cannot find symbol
error: for-each not applicable to expression type
Exception in thread "main" java.lang.IllegalArgumentException: duplicate element: rosso
Exception in thread "main" java.lang.UnsupportedOperationException
Exception in thread "main" java.lang.NullPointerException: Cannot invoke "java.lang.Integer.intValue()" because the return value of "java.util.Map.get(Object)" is null
Exception in thread "main" java.util.ConcurrentModificationException
```

Il frammento 7 non dà errori: che cosa stampa? Aggiungere `@Override` sopra il suo `equals` e leggere l'errore:

```
error: method does not override or implement a method from a supertype
```

---

## Livello 4 — In pratica

### Esercizio 10: Gruppi di studio

Ogni iscrizione è una stringa `nome:materia`:

```java
String[] iscrizioni = {
    "Anna:matematica", "Luca:inglese", "Sara:matematica", "Marco:storia", "Anna:inglese",
    "Luca:matematica", "Elena:fisica", "Sara:inglese", "Anna:storia"
};
```

Con un solo giro sull'array (dividere ogni riga con `split(":")`) riempire:
- `Map<String, List<String>> perMateria` (`TreeMap`): per ogni materia la lista degli iscritti. Se la materia non c'è ancora (`containsKey`) si mette una nuova `ArrayList`, poi si aggiunge il nome con `perMateria.get(materia).add(nome)`
- `Map<String, Integer> materiePerStudente` (`TreeMap`): quante materie ha scelto ogni studente
- `Set<String> studenti` (`TreeSet`)

Poi:
1. stampare i gruppi scorrendo `entrySet()`, gli studenti e la mappa `materiePerStudente`
2. trovare lo studente con più iscrizioni
3. un gruppo con un solo studente si annulla: togliere questi gruppi con un `Iterator<Map.Entry<String, List<String>>>` ottenuto da `perMateria.entrySet().iterator()`, stampando ogni gruppo annullato, poi stampare i gruppi confermati
4. stampare gli studenti rimasti senza gruppo: raccogliere in un `Set` tutti i nomi presenti nei gruppi confermati (`values()`), poi cercare gli studenti che non ci sono

Output atteso:

```
Gruppi:
  fisica: [Elena]
  inglese: [Luca, Anna, Sara]
  matematica: [Anna, Sara, Luca]
  storia: [Marco, Anna]
Studenti: [Anna, Elena, Luca, Marco, Sara]
Materie per studente: {Anna=3, Elena=1, Luca=2, Marco=1, Sara=2}
Più iscrizioni: Anna (3 materie)
Annullato fisica (solo Elena)
Gruppi confermati: {inglese=[Luca, Anna, Sara], matematica=[Anna, Sara, Luca], storia=[Marco, Anna]}
Senza gruppo: [Elena]
```

Perché i nomi dentro ogni gruppo non sono in ordine alfabetico, mentre le materie sì?

---

### Esercizio 11: Biblioteca di classe

Creare la classe `Libro` con `codice`, `titolo` e `autore` (String), costruttore, getter e `toString()` nel formato `<titolo> (<autore>)`. Due libri sono lo stesso libro se hanno lo stesso codice: scrivere `equals` (con `instanceof` e `Objects.equals`) e `hashCode` (con `Objects.hash`) solo sul codice.

Creare la classe `Biblioteca` con tre campi privati:
- `LinkedHashMap<String, Libro> catalogo`: codice → libro
- `Map<String, String> prestiti` (`LinkedHashMap`): codice → nome di chi ha il libro
- `Set<Libro> proposte` (`LinkedHashSet`): libri che gli studenti propongono di comprare

Metodi:
- `aggiungi(Libro l)`: `false` se il codice è già in catalogo
- `presta(String codice, String studente)`: restituisce il messaggio `<titolo>: prestato a <studente>`, `<titolo>: già in prestito a <nome>` oppure `<codice>: non in catalogo`
- `restituisci(String codice)`: `true` se il libro era in prestito (usare il valore restituito da `remove`)
- `disponibili()`: una nuova lista con i libri del catalogo non in prestito
- `libriDi(String studente)`: una nuova lista con i libri prestati a quello studente (scorrere `prestiti.entrySet()`)
- `autori()`: gli autori senza ripetizioni, in ordine alfabetico
- `proponi(Libro l)`: `false` se il libro è già in catalogo o è già stato proposto; altrimenti lo aggiunge alle proposte
- `getProposte()`
- `primoArrivato()` e `ultimoArrivato()`: il primo e l'ultimo libro inseriti (`firstEntry()` e `lastEntry()` di Java 21)

```java
Biblioteca b = new Biblioteca();
b.aggiungi(new Libro("L01", "Il barone rampante", "Calvino"));
b.aggiungi(new Libro("L02", "Le città invisibili", "Calvino"));
b.aggiungi(new Libro("L03", "La coscienza di Zeno", "Svevo"));
b.aggiungi(new Libro("L04", "Il fu Mattia Pascal", "Pirandello"));
b.aggiungi(new Libro("L05", "Uno, nessuno e centomila", "Pirandello"));
```

Nel main:
1. provare ad aggiungere di nuovo L03, stampare il primo e l'ultimo arrivato e gli autori
2. prestare L01 e L04 ad Anna, L03 a Luca, poi L01 a Marco e L09 a Marco
3. stampare i disponibili e i libri di Anna, restituire L01 due volte, poi ristampare i libri di Anna e i disponibili
4. proporre `L06` (`Il giardino dei Finzi-Contini`, Bassani) due volte, creando ogni volta un oggetto nuovo, poi `L07` (`L'isola di Arturo`, Morante) e `L02`; stampare le proposte

Output atteso:

```
Aggiunto di nuovo L03? false
Primo arrivato: Il barone rampante (Calvino), ultimo: Uno, nessuno e centomila (Pirandello)
Autori: [Calvino, Pirandello, Svevo]
---
Il barone rampante: prestato a Anna
Il fu Mattia Pascal: prestato a Anna
La coscienza di Zeno: prestato a Luca
Il barone rampante: già in prestito a Anna
L09: non in catalogo
Disponibili: [Le città invisibili (Calvino), Uno, nessuno e centomila (Pirandello)]
Libri di Anna: [Il barone rampante (Calvino), Il fu Mattia Pascal (Pirandello)]
Restituito L01? true
Restituito L01 di nuovo? false
Libri di Anna: [Il fu Mattia Pascal (Pirandello)]
Disponibili: [Il barone rampante (Calvino), Le città invisibili (Calvino), Uno, nessuno e centomila (Pirandello)]
---
Proposta Bassani: true
Proposta Bassani di nuovo: false
Proposta Morante: true
Proposta Calvino: false
Proposte: [Il giardino dei Finzi-Contini (Bassani), L'isola di Arturo (Morante)]
```

Perché i prestiti sono una `Map` e non una `List`? Perché `catalogo` è dichiarato `LinkedHashMap` e non `Map`? Che cosa cambierebbe in `proponi` se `Libro` non avesse `equals` e `hashCode`?

---

### Esercizio 12: Torneo di calcetto

Creare la classe `Torneo` con quattro campi privati:
- `List<String> risultati`: i risultati nell'ordine in cui si giocano, come `Leoni 2-1 Tigri`
- `Set<String> squadre` (`TreeSet`)
- `Map<String, Integer> punti` (`HashMap`): squadra → punti
- `Set<String> sconfitte` (`HashSet`): le squadre che hanno perso almeno una partita

Metodi:
- `registra(String casa, int golCasa, String ospite, int golOspite)`: salva il risultato, aggiunge le squadre e assegna i punti (3 a chi vince, 0 a chi perde, 1 a testa in caso di pareggio) con un metodo privato `aggiungiPunti(String squadra, int p)` che usa `getOrDefault`. Anche una squadra che perde deve comparire in `punti`, con 0.
- `puntiDi(String squadra)`: 0 se la squadra non c'è
- `stampaRisultati()`: i risultati numerati da 1
- `stampaClassifica()`: dal punteggio più alto, a parità di punti in ordine alfabetico. Si mettono i punteggi in un `TreeSet<Integer>` creato da `punti.values()`, si scorre `reversed()` e per ogni punteggio si stampano le squadre che lo hanno. Formato: `String.format("  %d. %-7s %d punti", ...)`
- `capolista()`: la lista delle squadre con il punteggio massimo (`getLast()` sul `TreeSet` dei punteggi)
- `imbattute()`: le squadre che non hanno mai perso, in ordine alfabetico
- `getSquadre()`

```java
Torneo t = new Torneo();
t.registra("Leoni", 2, "Tigri", 1);
t.registra("Aquile", 0, "Orsi", 0);
t.registra("Tigri", 3, "Orsi", 0);
t.registra("Leoni", 1, "Aquile", 1);
t.registra("Orsi", 2, "Leoni", 1);
t.registra("Aquile", 2, "Tigri", 0);
```

Nel main stampare risultati, squadre, classifica, capolista, imbattute e i punti dei `Leoni` e dei `Lupi`.

Output atteso:

```
Risultati:
  1. Leoni 2-1 Tigri
  2. Aquile 0-0 Orsi
  3. Tigri 3-0 Orsi
  4. Leoni 1-1 Aquile
  5. Orsi 2-1 Leoni
  6. Aquile 2-0 Tigri
Squadre: [Aquile, Leoni, Orsi, Tigri]
Classifica:
  1. Aquile  5 punti
  2. Leoni   4 punti
  3. Orsi    4 punti
  4. Tigri   3 punti
Capolista: [Aquile]
Imbattute: [Aquile]
Punti dei Leoni: 4
Punti dei Lupi: 0
```

Per ogni campo di `Torneo` spiegare perché è una `List`, un `Set` o una `Map`. Perché il `TreeSet` dei punteggi ha 3 elementi e non 4?
