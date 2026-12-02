// Esercizio 10 · Registro scolastico
// Obiettivo: riusare una classe già scritta dentro una classe che ne gestisce un array
public class Main {
    public static void main(String[] args) {
        Registro registro = new Registro(5);

        StudenteVoti anna = new StudenteVoti("Anna", 4);
        anna.aggiungiVoto(28);
        anna.aggiungiVoto(30);
        anna.aggiungiVoto(25);
        anna.aggiungiVoto(27);

        StudenteVoti marco = new StudenteVoti("Marco", 4);
        marco.aggiungiVoto(22);
        marco.aggiungiVoto(24);
        marco.aggiungiVoto(19);
        marco.aggiungiVoto(26);

        StudenteVoti luca = new StudenteVoti("Luca", 4);
        luca.aggiungiVoto(30);
        luca.aggiungiVoto(29);

        StudenteVoti sara = new StudenteVoti("Sara", 4);
        sara.aggiungiVoto(18);
        sara.aggiungiVoto(21);
        sara.aggiungiVoto(24);
        sara.aggiungiVoto(25);

        registro.iscrivi(anna);
        registro.iscrivi(marco);
        registro.iscrivi(luca);
        registro.iscrivi(sara);

        System.out.println("Pagella:");
        registro.stampaPagella();
        System.out.println("Media della classe: " + registro.getMediaClasse());
        System.out.println("Migliore: " + registro.getMigliore());

        // La ricerca restituisce null se il nome non c'è
        StudenteVoti trovato = registro.cercaPerNome("Marco");
        System.out.println("Ricerca di Marco: " + trovato);
        trovato = registro.cercaPerNome("Giulia");
        System.out.println("Ricerca di Giulia: " + trovato);
    }
}
