public class Lampadina {

    // Gli stati possibili: costanti, così un errore di battitura diventa un errore di compilazione
    private static final String ACCESA = "ACCESA";
    private static final String SPENTA = "SPENTA";
    private static final String ROTTA = "ROTTA";

    private String stato;
    private int azionamenti;
    private int maxAzionamenti;

    public Lampadina(int maxAzionamenti) {
        this.maxAzionamenti = maxAzionamenti;
        this.azionamenti = 0;
        this.stato = SPENTA;
    }

    public String getStato() {
        return stato;
    }

    public void aziona() {
        // Una lampadina rotta resta rotta
        if (stato.equals(ROTTA)) {
            return;
        }
        azionamenti++;
        if (azionamenti == maxAzionamenti) {
            stato = ROTTA;
        } else if (stato.equals(ACCESA)) {
            stato = SPENTA;
        } else {
            stato = ACCESA;
        }
    }
}
