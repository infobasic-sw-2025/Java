// Esercizio 11 · Mediateca della scuola
public final class Libro extends Articolo {
    private String autore;

    public Libro(String codice, String titolo, String autore) {
        super(codice, titolo);
        this.autore = autore;
    }

    public String getAutore() {
        return autore;
    }

    @Override
    public String descrizione() {
        return "Libro: " + getTitolo() + " di " + autore;
    }
}
