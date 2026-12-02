// Esercizio 11 · Mediateca della scuola
public sealed abstract class Articolo permits Libro, Rivista, Film {
    private String codice;
    private String titolo;

    public Articolo(String codice, String titolo) {
        this.codice = codice;
        this.titolo = titolo;
    }

    public String getCodice() {
        return codice;
    }

    public String getTitolo() {
        return titolo;
    }

    public abstract String descrizione();

    @Override
    public String toString() {
        return codice + " " + descrizione();
    }
}
