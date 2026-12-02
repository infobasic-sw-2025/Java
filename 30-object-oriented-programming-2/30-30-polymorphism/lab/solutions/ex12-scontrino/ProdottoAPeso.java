// Esercizio 12 · Scontrino del supermercato
public final class ProdottoAPeso extends Prodotto {
    private double prezzoKg;
    private int grammi;

    public ProdottoAPeso(String nome, double prezzoKg, int grammi) {
        super(nome);
        this.prezzoKg = prezzoKg;
        this.grammi = grammi;
    }

    public double getPrezzoKg() {
        return prezzoKg;
    }

    public int getGrammi() {
        return grammi;
    }

    @Override
    public double prezzo() {
        return prezzoKg * grammi / 1000;
    }
}
