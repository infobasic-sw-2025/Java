// Esercizio 11 · Parco divertimenti
public abstract class Attrazione {
    private String nome;
    private int gettoni;

    public Attrazione(String nome, int gettoni) {
        this.nome = nome;
        this.gettoni = gettoni;
    }

    public String getNome() {
        return nome;
    }

    public int getGettoni() {
        return gettoni;
    }

    public abstract boolean adatta(int altezzaCm);

    public abstract String descrizione();

    @Override
    public String toString() {
        return nome;
    }
}
