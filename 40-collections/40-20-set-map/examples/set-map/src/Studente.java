import java.util.Objects;

// Uno studente: due studenti sono uguali se hanno lo stesso nome e la stessa classe
public class Studente {

    private String nome;
    private String classe;

    public Studente(String nome, String classe) {
        this.nome = nome;
        this.classe = classe;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Studente s)) return false;
        return Objects.equals(nome, s.nome) && Objects.equals(classe, s.classe);
    }

    // stessi campi di equals: oggetti uguali danno lo stesso numero
    @Override
    public int hashCode() {
        return Objects.hash(nome, classe);
    }

    @Override
    public String toString() {
        return nome + " (" + classe + ")";
    }
}
