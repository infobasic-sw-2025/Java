// Esercizio 5 · L'eccezione risale
public class Main {

    static int pullmanNecessari(int partecipanti, int postiPerPullman) {
        System.out.println("  inizio pullmanNecessari");
        int pullman = partecipanti / postiPerPullman;
        if (partecipanti % postiPerPullman != 0) {
            pullman++; // serve un pullman in più per chi avanza
        }
        System.out.println("  fine pullmanNecessari");
        return pullman;
    }

    static void stampaPreventivo(String meta, int partecipanti, int posti) {
        System.out.println("inizio stampaPreventivo: " + meta);
        int pullman = pullmanNecessari(partecipanti, posti);
        System.out.println(meta + ": " + pullman + " pullman per " + partecipanti + " partecipanti");
        System.out.println("fine stampaPreventivo: " + meta);
    }

    public static void main(String[] args) {
        String[] mete = {"Firenze", "Verona", "Torino"};
        int[] partecipanti = {95, 60, 40};
        int[] posti = {50, 0, 54};

        for (int i = 0; i < mete.length; i++) {
            // l'eccezione risale da pullmanNecessari a stampaPreventivo e si ferma qui
            try {
                stampaPreventivo(mete[i], partecipanti[i], posti[i]);
            } catch (ArithmeticException e) {
                System.out.println("Preventivo per " + mete[i] + " non calcolato: " + e.getMessage());
            }
        }
        System.out.println("Preventivi finiti");
    }
}
