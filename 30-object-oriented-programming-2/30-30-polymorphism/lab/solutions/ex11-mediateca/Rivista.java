// Esercizio 11 · Mediateca della scuola
public final class Rivista extends Articolo {
    private int numero;

    public Rivista(String codice, String titolo, int numero) {
        super(codice, titolo);
        this.numero = numero;
    }

    @Override
    public String descrizione() {
        return "Rivista: " + getTitolo() + " n. " + numero;
    }
}
