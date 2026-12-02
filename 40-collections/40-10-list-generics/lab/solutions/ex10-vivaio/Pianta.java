// Esercizio 10 · Vivaio
public class Pianta {
    private String nome;
    private int prezzo; // EUR
    private int quantita;

    public Pianta(String nome, int prezzo, int quantita) {
        this.nome = nome;
        this.prezzo = prezzo;
        this.quantita = quantita;
    }

    public String getNome() {
        return nome;
    }

    public int getPrezzo() {
        return prezzo;
    }

    public int getQuantita() {
        return quantita;
    }

    @Override
    public String toString() {
        return nome + " x" + quantita + " (" + prezzo + " EUR)";
    }
}
