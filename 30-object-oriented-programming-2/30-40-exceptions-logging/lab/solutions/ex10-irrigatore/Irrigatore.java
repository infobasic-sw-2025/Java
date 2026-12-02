// Esercizio 10 · L'irrigatore del giardino
import java.util.logging.Logger;

public class Irrigatore {
    private static final Logger logger = Logger.getLogger(Irrigatore.class.getName());

    private String zona;
    private int minutiTotali;

    public Irrigatore(String zona) {
        this.zona = zona;
    }

    public int getMinutiTotali() {
        return minutiTotali;
    }

    public void avvia(int minuti) {
        logger.fine("Richiesta per " + zona + ": " + minuti + " minuti"); // FINE: non si vede
        if (minuti <= 0) {
            logger.severe("Durata non valida per " + zona + ": " + minuti + " minuti");
            return;
        }
        if (minuti > 60) {
            logger.warning("Irrigazione lunga per " + zona + ": " + minuti + " minuti");
        }
        minutiTotali += minuti;
        logger.info("Irrigazione " + zona + " per " + minuti + " minuti");
    }
}
