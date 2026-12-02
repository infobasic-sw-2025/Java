// Esercizio 8 · Il parcheggio
// Checked: il parcheggio pieno è una situazione normale, chi chiama deve gestirla
public class ParcheggioPienoException extends Exception {
    private String targa;

    public ParcheggioPienoException(String targa) {
        super("Parcheggio pieno, " + targa + " non può entrare");
        this.targa = targa;
    }

    public String getTarga() {
        return targa;
    }
}
