# Esercizio CRUD - Gestione Utenti

**Stack:** React (FE) + Javalin (BE)

---

## VERSIONE 1.0

- Memorizzare per ogni utente: username, password, email, data di nascita, data di registrazione
  - La data di registrazione è solo per il BE (timestamp), non visibile in maschera
- Database mock tramite Collection
- Due repository GitHub separati (FE e BE)
- Documentare le API con Postman
- Framework grafico a vostra scelta
- Dati di test caricati all'avvio tramite costruttore della classe di Mock
- Validazioni utente (BE e FE):
  - Username: 3-10 caratteri
  - Email: pattern valido
  - Età: maggiorenne
  - Password: minimo 8 caratteri + almeno 1 carattere speciale + criptata nel DB

---

## VERSIONE 2.0

- Proteggere le API CRUD con autenticazione Basic Auth
  - Credenziali: `admin` / `admin`
- Versionare le API: `/api/v1/users`, `/api/v2/users`