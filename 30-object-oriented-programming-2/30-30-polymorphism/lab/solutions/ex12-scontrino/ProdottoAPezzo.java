// Esercizio 12 · Scontrino del supermercato
public final class ProdottoAPezzo extends Prodotto {
    private double prezzoUnitario;
    private int quantita;

    public ProdottoAPezzo(String nome, double prezzoUnitario, int quantita) {
        super(nome);
        this.prezzoUnitario = prezzoUnitario;
        this.quantita = quantita;
    }

    public double getPrezzoUnitario() {
        return prezzoUnitario;
    }

    public int getQuantita() {
        return quantita;
    }

    @Override
    public double prezzo() {
        return prezzoUnitario * quantita;
    }
}
