// Esercizio 3 · Biglietti del cinema
public class Main {
    public static void main(String[] args) {
        Biglietto[] venduti = {
            new Biglietto("Dune", 9.0),
            new BigliettoRidotto("Dune", 9.0),
            new BigliettoStudente("Dune", 9.0),
            new BigliettoRidotto("Wicked", 8.0)
        };

        double incasso = 0;
        for (Biglietto b : venduti) {
            b.stampa();
            incasso += b.prezzo();
        }
        System.out.println(String.format("Incasso: %.2f EUR", incasso));
    }
}
