public class Main {
    public static void main(String[] args) {
        GestorePrenotazioni gestore = new GestorePrenotazioni(3, 5);

        Prenotazione p1 = new PrenotazioneSingola("S1", Sala.ESTERNO);
        Prenotazione p2 = new PrenotazioneSingola("S2", Sala.ESTERNO);
        Prenotazione p3 = new PrenotazioneSingola("S3", Sala.INTERNO);
        Prenotazione g1 = new PrenotazioneGruppo("G1", 2);
        Prenotazione g2 = new PrenotazioneGruppo("G2", 4);
        Prenotazione g3 = new PrenotazioneGruppo("G3", 3);
        Prenotazione g4 = new PrenotazioneGruppo("G4", 3);

        System.out.println("S1: " + gestore.prenota(p1));
        System.out.println("S2: " + gestore.prenota(p2));
        System.out.println("S3: " + gestore.prenota(p3));
        System.out.println("G1: " + gestore.prenota(g1));
        System.out.println("G2: " + gestore.prenota(g2));
        System.out.println("G3: " + gestore.prenota(g3));
        stampaSale(gestore);

        System.out.println("Termina G3: " + gestore.terminaPrenotazione(g3));
        System.out.println("Termina G3 di nuovo: " + gestore.terminaPrenotazione(g3));
        System.out.println("G4: " + gestore.prenota(g4));
        stampaSale(gestore);
    }

    public static void stampaSale(GestorePrenotazioni gestore) {
        System.out.println("Interno (" + gestore.getLiberiInterno() + " liberi):");
        for (Prenotazione p : gestore.prenotazioniInterno()) {
            System.out.println("  " + p);
        }
        System.out.println("Esterno (" + gestore.getLiberiEsterno() + " liberi):");
        for (Prenotazione p : gestore.prenotazioniEsterno()) {
            System.out.println("  " + p);
        }
    }
}
