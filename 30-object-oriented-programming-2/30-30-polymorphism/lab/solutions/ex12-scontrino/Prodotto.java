// Esercizio 12 · Scontrino del supermercato
public sealed abstract class Prodotto permits ProdottoAPezzo, ProdottoAPeso, ProdottoInOfferta {
    private String nome;

    public Prodotto(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    public abstract double prezzo();
}
