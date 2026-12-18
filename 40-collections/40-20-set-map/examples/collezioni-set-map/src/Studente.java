import java.util.Objects;

public class Studente {

    private final String nome;
    private final String classe;

    public Studente(String nome, String classe) {
        this.nome = Objects.requireNonNull(nome, "nome");
        this.classe = Objects.requireNonNull(classe, "classe");
    }

    public String getNome() {
        return nome;
    }

    public String getClasse() {
        return classe;
    }

    @Override
    public boolean equals(Object altro) {
        if (this == altro) {
            return true;
        }
        if (!(altro instanceof Studente studente)) {
            return false;
        }
        return nome.equals(studente.nome) && classe.equals(studente.classe);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nome, classe);
    }

    @Override
    public String toString() {
        return nome + " (" + classe + ")";
    }
}
