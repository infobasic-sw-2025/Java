public class Studente implements Comparable<Studente> {
    private String nome;
    private int voto;

    public Studente(String nome, int voto) {
        this.nome = nome;
        this.voto = voto;
    }

    // Ordine naturale: voto dal più alto al più basso, a pari voto per nome
    @Override
    public int compareTo(Studente altro) {
        if (this.voto != altro.voto) {
            return altro.voto - this.voto;
        }
        return this.nome.compareTo(altro.nome);
    }

    @Override
    public String toString() {
        return nome + " (" + voto + ")";
    }
}
