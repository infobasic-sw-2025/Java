// Esercizio 11 · Il robot aspirapolvere
import java.util.logging.Logger;

public class Robot {
    private static final Logger logger = Logger.getLogger(Robot.class.getName());

    private int batteria; // in percentuale, 1% al minuto

    public Robot(int batteria) {
        this.batteria = batteria;
    }

    public int getBatteria() {
        return batteria;
    }

    public void pulisci(String stanza, int minuti) {
        if (minuti <= 0) {
            throw new IllegalArgumentException("Minuti non validi: " + minuti);
        }
        if (minuti > batteria) {
            throw new BatteriaScaricaException(stanza, minuti, batteria);
        }
        batteria -= minuti;
        logger.info("Pulizia " + stanza + ": " + minuti + " minuti, batteria al " + batteria + "%");
    }
}
