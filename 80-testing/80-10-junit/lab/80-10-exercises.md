# 80.10 JUnit — Esercizi di laboratorio

## Livello 1 — Base

### Esercizio 1 — Testare la somma

Data la classe `Calcolatrice` con il metodo `int somma(int a, int b)`, scrivi una classe di test `CalcolatriceTest` con almeno 3 test per il metodo `somma`:
- somma di due positivi
- somma con zero
- somma di due negativi

Ogni test deve usare `assertEquals`.

---

### Esercizio 2 — Testare isPari

Aggiungi alla `Calcolatrice` il metodo `boolean isPari(int n)` che restituisce `true` se il numero è pari. Scrivi almeno 3 test: un numero pari, un numero dispari, zero.

Usa `assertTrue` e `assertFalse`.

---

### Esercizio 3 — Testare il massimo

Scrivi una classe `Matematica` con il metodo `int max(int a, int b)` che restituisce il maggiore tra due numeri. Scrivi la classe `MatematicaTest` con almeno 3 test:
- `a` maggiore di `b`
- `b` maggiore di `a`
- `a` uguale a `b`

---

### Esercizio 4 — Testare le eccezioni

Scrivi una classe `Validatore` con il metodo `void validaEta(int eta)` che lancia `IllegalArgumentException` se l'età è negativa o maggiore di 150. Scrivi i test per verificare:
- un'età valida non lancia eccezione (basta chiamare il metodo: se lancia un'eccezione, il test fallisce)
- un'età negativa lancia `IllegalArgumentException`
- un'età maggiore di 150 lancia `IllegalArgumentException`

Usa `assertThrows`.

---

## Livello 2 — Intermedio

### Esercizio 5 — Borsellino con @BeforeEach

Scrivi una classe `Borsellino` con i metodi `aggiungi(double euro)`, `spendi(double euro)` e `getContanti()`. Il borsellino parte vuoto. Entrambi i metodi lanciano `IllegalArgumentException` se l'importo è zero o negativo; `spendi` la lancia anche se i contanti non bastano, con il messaggio `"Contanti insufficienti"`.

Scrivi `BorsellinoTest` con `@BeforeEach` per creare il borsellino. Testa:
- un borsellino nuovo è vuoto
- `aggiungi` aumenta i contanti
- `spendi` li diminuisce
- spendere più di quello che c'è lancia l'eccezione, con il messaggio giusto
- aggiungere un importo negativo lancia l'eccezione

---

### Esercizio 6 — Testare una lista

Scrivi una classe `ListaSpesa` che gestisce una lista di stringhe (internamente usa un `ArrayList<String>`). Metodi: `aggiungi(String prodotto)`, `rimuovi(String prodotto)`, `contiene(String prodotto)`, `dimensione()`.

Scrivi i test per ogni metodo. Usa `assertEquals`, `assertTrue`, `assertFalse`.

---

### Esercizio 7 — @DisplayName e test parametrici

Riprendi i test dell'esercizio 5 e aggiungi `@DisplayName` a ogni metodo di test. Verifica che i nomi compaiano nel pannello Run di IntelliJ.

Poi riscrivi i test dell'esercizio 1 come un unico `@ParameterizedTest` con `@CsvSource`, una riga per ogni caso (`a`, `b`, risultato atteso).

---

### Esercizio 8 — Testare la conversione

Scrivi una classe `Convertitore` con:
- `double celsiusToFahrenheit(double c)` → formula: c * 9/5 + 32
- `double fahrenheitToCelsius(double f)` → formula: (f - 32) * 5/9

Scrivi i test per entrambi i metodi. Attenzione: per confrontare `double` usa `assertEquals(atteso, effettivo, delta)` con un delta di `0.001`.

---

## Livello 3 — Avanzato

### Esercizio 9 — Rubrica con ricerca

Scrivi una classe `Rubrica` che gestisce una mappa `Map<String, String>` (nome → telefono). Metodi:
- `void aggiungi(String nome, String telefono)` — lancia eccezione se il nome è null o vuoto
- `String cerca(String nome)` — restituisce il telefono, o `null` se non trovato
- `boolean rimuovi(String nome)` — restituisce `true` se rimosso, `false` se non esisteva
- `int dimensione()`

Scrivi almeno 8 test. Usa `assertNull`, `assertNotNull`, `assertEquals`, `assertThrows`, `assertTrue`, `assertFalse`.

---

### Esercizio 10 — Prima il test (TDD)

Una password è valida se ha almeno 8 caratteri, almeno una cifra e almeno una lettera maiuscola. Lavora nell'ordine del TDD:

1. Crea la classe `Password` con il metodo `boolean isValida(String p)` che per ora restituisce sempre `false`.
2. Scrivi `PasswordTest`: una password valida, una troppo corta, una senza cifre, una senza maiuscole. Esegui i test: il primo è rosso.
3. Scrivi il codice di `isValida` finché tutti i test sono verdi.
4. Aggiungi un test per `null`: che cosa deve succedere? Decidilo, scrivi il test e poi il codice.
