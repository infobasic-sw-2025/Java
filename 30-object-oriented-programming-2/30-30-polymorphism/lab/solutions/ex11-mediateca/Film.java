// Esercizio 11 · Mediateca della scuola
public final class Film extends Articolo {
    private int minuti;

    public Film(String codice, String titolo, int minuti) {
        super(codice, titolo);
        this.minuti = minuti;
    }

    @Override
    public String descrizione() {
        return "Film: " + getTitolo() + " (" + minuti + " min)";
    }
}
