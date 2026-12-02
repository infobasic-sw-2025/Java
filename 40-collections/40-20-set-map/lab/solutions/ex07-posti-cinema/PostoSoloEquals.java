// Esercizio 7 · Posti al cinema (versione 2: solo equals, contratto violato)
public class PostoSoloEquals {
    private char fila;
    private int numero;

    public PostoSoloEquals(char fila, int numero) {
        this.fila = fila;
        this.numero = numero;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        return o instanceof PostoSoloEquals p && fila == p.fila && numero == p.numero;
    }

    @Override
    public String toString() {
        return "" + fila + numero;
    }
}
