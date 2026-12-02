public class Libro {

    private String titolo;
    private String autore;
    private boolean disponibile;

    public Libro(String titolo, String autore) {
        this.titolo = titolo;
        this.autore = autore;
        this.disponibile = true;
    }

    public String getTitolo() {
        return titolo;
    }

    public String getAutore() {
        return autore;
    }

    // Getter di un boolean: is invece di get
    public boolean isDisponibile() {
        return disponibile;
    }

    public boolean presta() {
        if (disponibile) {
            disponibile = false;
            return true;
        }
        return false;
    }

    public void restituisci() {
        disponibile = true;
    }

    public String toString() {
        return titolo + " di " + autore + (disponibile ? " (disponibile)" : " (in prestito)");
    }
}
