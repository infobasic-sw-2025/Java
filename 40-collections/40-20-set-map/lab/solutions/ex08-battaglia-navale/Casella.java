// Esercizio 8 · Battaglia navale
import java.util.Objects;

public class Casella {
    private char riga;
    private int colonna;

    public Casella(char riga, int colonna) {
        this.riga = riga;
        this.colonna = colonna;
    }

    // Da un testo come "B3"
    public Casella(String testo) {
        this(testo.charAt(0), Integer.parseInt(testo.substring(1)));
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        return o instanceof Casella c && riga == c.riga && colonna == c.colonna;
    }

    @Override
    public int hashCode() {
        return Objects.hash(riga, colonna);
    }

    @Override
    public String toString() {
        return "" + riga + colonna;
    }
}
