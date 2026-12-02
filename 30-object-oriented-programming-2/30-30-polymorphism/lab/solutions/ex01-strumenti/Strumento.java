// Esercizio 1 · Strumenti musicali
public abstract class Strumento {
    private String nome;

    public Strumento(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    // Ogni strumento suona a modo suo
    public abstract String suona();
}
