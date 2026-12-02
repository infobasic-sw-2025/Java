// Esercizio 12 · Il centro padel
import java.util.logging.Logger;

public class CentroPadel {
    private static final Logger logger = Logger.getLogger(CentroPadel.class.getName());

    public static final int APERTURA = 9;
    public static final int CHIUSURA = 22; // l'ultima ora prenotabile è 21

    // prenotazioni[campo - 1][ora]: il nome di chi ha prenotato, null se libero
    private String[][] prenotazioni;

    public CentroPadel(int campi) {
        prenotazioni = new String[campi][24];
    }

    // Validazione comune a prenota e disdici
    private void controlla(int campo, int ora) {
        if (campo < 1 || campo > prenotazioni.length) {
            throw new IllegalArgumentException("Campo inesistente: " + campo);
        }
        if (ora < APERTURA || ora >= CHIUSURA) {
            throw new IllegalArgumentException("Orario non valido: " + ora);
        }
    }

    // 20 EUR l'ora, 25 EUR dalle 18 in poi
    public static int prezzo(int ora) {
        return ora >= 18 ? 25 : 20;
    }

    public void prenota(int campo, int ora, String giocatore) throws CampoOccupatoException {
        controlla(campo, ora);
        if (giocatore == null || giocatore.isBlank()) {
            throw new IllegalArgumentException("Nome del giocatore mancante");
        }
        String occupante = prenotazioni[campo - 1][ora];
        if (occupante != null) {
            throw new CampoOccupatoException(campo, ora, occupante);
        }
        prenotazioni[campo - 1][ora] = giocatore;
        logger.info("Campo " + campo + " alle " + ora + " prenotato da " + giocatore + " (" + prezzo(ora) + " EUR)");
    }

    public void disdici(int campo, int ora) {
        controlla(campo, ora);
        String occupante = prenotazioni[campo - 1][ora];
        if (occupante == null) {
            throw new IllegalStateException("Il campo " + campo + " alle " + ora + " non è prenotato");
        }
        prenotazioni[campo - 1][ora] = null;
        logger.info("Disdetta di " + occupante + ": campo " + campo + " alle " + ora + " di nuovo libero");
    }

    public void stampaPrenotazioni() {
        int incasso = 0;
        System.out.println("Prenotazioni:");
        for (int c = 0; c < prenotazioni.length; c++) {
            for (int ora = APERTURA; ora < CHIUSURA; ora++) {
                if (prenotazioni[c][ora] != null) {
                    System.out.println(String.format("  campo %d ore %d  %-6s %d EUR", c + 1, ora, prenotazioni[c][ora], prezzo(ora)));
                    incasso += prezzo(ora);
                }
            }
        }
        System.out.println("Incasso previsto: " + incasso + " EUR");
    }
}
