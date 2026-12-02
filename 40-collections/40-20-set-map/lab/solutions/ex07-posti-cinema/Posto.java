// Esercizio 7 · Posti al cinema (versione 3: equals e hashCode)
import java.util.Objects;

public class Posto {
    private char fila;
    private int numero;

    public Posto(char fila, int numero) {
        this.fila = fila;
        this.numero = numero;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        return o instanceof Posto p && fila == p.fila && numero == p.numero;
    }

    // Stessi campi di equals: oggetti uguali hanno lo stesso hashCode
    @Override
    public int hashCode() {
        return Objects.hash(fila, numero);
    }

    @Override
    public String toString() {
        return "" + fila + numero;
    }
}
