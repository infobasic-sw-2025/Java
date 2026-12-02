// Esercizio 9 · Trova l'errore (frammento 7 corretto)
import java.util.Objects;

public class Tessera {
    private int numero;

    public Tessera(int numero) {
        this.numero = numero;
    }

    // Il parametro è Object: così è un override e HashSet lo usa
    @Override
    public boolean equals(Object o) {
        return o instanceof Tessera t && numero == t.numero;
    }

    @Override
    public int hashCode() {
        return Objects.hash(numero);
    }
}
