# Lab — Maven

## Esercizio 1: Il pom minimo

Crea a mano (senza IntelliJ) un file `pom.xml` valido per un progetto con:
- groupId: `it.infobasic`
- artifactId: `lab-maven`
- version: `1.0-SNAPSHOT`

Verifica che `mvn validate` non dia errori.

## Esercizio 2: Struttura a mano

Partendo dal pom dell'esercizio 1, crea manualmente la struttura di cartelle standard di Maven e una classe `Main.java` nel package `it.infobasic` che stampa "Ciao da Maven!". Compila con `mvn compile` e verifica che i `.class` appaiano in `target/classes/`.

## Esercizio 3: Proprietà Java

Il progetto dell'esercizio 2 probabilmente non compila con la versione di Java corretta. Aggiungi al pom la proprietà `maven.compiler.release` impostata a 21 e `project.build.sourceEncoding` a UTF-8. Ricompila con `mvn clean compile`.

## Esercizio 4: Aggiungere Gson

Aggiungi la dipendenza Gson (versione 2.11.0) al pom del progetto. Modifica `Main.java` in modo che:
1. Crei un oggetto con almeno due campi (es. nome e cognome)
2. Lo converta in JSON con `Gson.toJson()`
3. Stampi il JSON risultante

Compila e verifica che funzioni.

## Esercizio 5: Creare il JAR

Esegui `mvn clean package` e individua il file JAR generato nella cartella `target/`. Quale nome ha il JAR? Da cosa dipende quel nome?

## Esercizio 6: Coordinate Maven

Vai su `https://search.maven.org` e cerca le coordinate Maven delle seguenti librerie:
1. Apache Commons Lang (commons-lang3)
2. SLF4J API (slf4j-api)
3. Jackson Databind (jackson-databind)

Per ciascuna, scrivi il blocco `<dependency>` completo con groupId, artifactId e l'ultima versione stabile.

## Esercizio 7: Scope test

Aggiungi JUnit 5 (`org.junit.jupiter:junit-jupiter:5.11.0`) al pom con scope `test`. Crea una classe di test in `src/test/java/` che verifichi un metodo della tua classe. Esegui `mvn test` e controlla il report in `target/surefire-reports/`.

## Esercizio 8: Clean e target

Esegui i seguenti comandi in sequenza e osserva cosa succede alla cartella `target/` dopo ciascuno:
1. `mvn compile` — cosa contiene target?
2. `mvn package` — cosa si aggiunge?
3. `mvn clean` — cosa resta?
4. `mvn clean compile` — che differenza c'è rispetto al punto 1?

## Esercizio 9: Dipendenze multiple

Crea un nuovo progetto Maven con due dipendenze:
- Gson 2.11.0 (scope compile)
- JUnit 5 (scope test)

Scrivi una classe che usa Gson e un test che verifica la serializzazione. Esegui `mvn clean test` e verifica che tutti i test passino.

## Esercizio 10: Progetto da IntelliJ

Crea un progetto Maven da IntelliJ con:
- groupId: `it.infobasic`
- artifactId: `rubrica`

Aggiungi Gson come dipendenza. Crea una classe `Contatto` (nome, telefono, email) e una classe `App` che:
1. Crea una lista di tre contatti
2. Serializza la lista in JSON
3. Salva il JSON in un file `contatti.json` nella cartella del progetto
4. Rilegge il file e ricostruisce la lista di contatti

Compila con `mvn clean package`.
