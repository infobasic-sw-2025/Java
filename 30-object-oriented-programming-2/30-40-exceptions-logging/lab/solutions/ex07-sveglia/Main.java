// Esercizio 7 · La sveglia
public class Main {
    public static void main(String[] args) {
        // Parte 1: il costruttore valida i dati
        int[] ore = {7, 24, 6, 13};
        int[] minuti = {30, 0, 75, 15};
        String[] etichette = {"Scuola", "Allenamento", "Treno", " "};

        for (int i = 0; i < ore.length; i++) {
            try {
                Sveglia s = new Sveglia(ore[i], minuti[i], etichette[i]);
                System.out.println("Creata: " + s);
            } catch (IllegalArgumentException e) {
                System.out.println("Sveglia non creata: " + e.getMessage());
            }
        }

        // Parte 2: argomento sbagliato o oggetto nello stato sbagliato
        System.out.println("---");
        Sveglia partita = new Sveglia(23, 50, "Partita");
        partita.posticipa(15);
        System.out.println("Posticipata: " + partita);

        try {
            partita.posticipa(45);
        } catch (IllegalArgumentException e) {
            System.out.println("Errore: " + e.getMessage());
        }

        partita.spegni();
        System.out.println("Spenta: " + partita);

        try {
            partita.spegni();
        } catch (IllegalStateException e) {
            System.out.println("Errore: " + e.getMessage());
        }

        try {
            partita.posticipa(5);
        } catch (IllegalStateException e) {
            System.out.println("Errore: " + e.getMessage());
        }
    }
}
