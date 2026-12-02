// Esercizio 7 · La sveglia
public class Sveglia {
    private int ore;
    private int minuti;
    private String etichetta;
    private boolean attiva;

    // Il costruttore rifiuta i valori non ammessi: l'oggetto non viene creato
    public Sveglia(int ore, int minuti, String etichetta) {
        if (ore < 0 || ore > 23) {
            throw new IllegalArgumentException("Ora non valida: " + ore);
        }
        if (minuti < 0 || minuti > 59) {
            throw new IllegalArgumentException("Minuti non validi: " + minuti);
        }
        if (etichetta == null || etichetta.isBlank()) {
            throw new IllegalArgumentException("Etichetta mancante");
        }
        this.ore = ore;
        this.minuti = minuti;
        this.etichetta = etichetta;
        this.attiva = true;
    }

    public void posticipa(int quanti) {
        if (!attiva) {
            throw new IllegalStateException("La sveglia " + etichetta + " è spenta");
        }
        if (quanti < 1 || quanti > 30) {
            throw new IllegalArgumentException("Posticipo non valido: " + quanti + " minuti");
        }
        int totale = ore * 60 + minuti + quanti;
        ore = (totale / 60) % 24; // dopo le 23:59 si torna a 00:00
        minuti = totale % 60;
    }

    public void spegni() {
        if (!attiva) {
            throw new IllegalStateException("La sveglia " + etichetta + " è già spenta");
        }
        attiva = false;
    }

    @Override
    public String toString() {
        return String.format("%02d:%02d %s (%s)", ore, minuti, etichetta, attiva ? "attiva" : "spenta");
    }
}
