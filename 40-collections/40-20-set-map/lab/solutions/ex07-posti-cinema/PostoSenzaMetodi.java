// Esercizio 7 · Posti al cinema (versione 1: niente equals e hashCode)
public class PostoSenzaMetodi {
    private char fila;
    private int numero;

    public PostoSenzaMetodi(char fila, int numero) {
        this.fila = fila;
        this.numero = numero;
    }

    @Override
    public String toString() {
        return "" + fila + numero;
    }
}
