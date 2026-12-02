// Esercizio 11 · Biblioteca di classe
import java.util.Objects;

public class Libro {
    private String codice;
    private String titolo;
    private String autore;

    public Libro(String codice, String titolo, String autore) {
        this.codice = codice;
        this.titolo = titolo;
        this.autore = autore;
    }

    public String getCodice() {
        return codice;
    }

    public String getTitolo() {
        return titolo;
    }

    public String getAutore() {
        return autore;
    }

    // Due libri sono lo stesso libro se hanno lo stesso codice
    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        return o instanceof Libro l && Objects.equals(codice, l.codice);
    }

    @Override
    public int hashCode() {
        return Objects.hash(codice);
    }

    @Override
    public String toString() {
        return titolo + " (" + autore + ")";
    }
}
