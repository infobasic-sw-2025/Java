// Esercizio 12 · Scontrino del supermercato
// Offerta 3x2: ogni 3 pezzi, uno è gratis
public final class ProdottoInOfferta extends Prodotto {
    private double prezzoUnitario;
    private int quantita;

    public ProdottoInOfferta(String nome, double prezzoUnitario, int quantita) {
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
        int gratis = quantita / 3;
        return prezzoUnitario * (quantita - gratis);
    }

    // Esiste solo qui: da fuori si raggiunge con instanceof
    public double risparmio() {
        return prezzoUnitario * (quantita / 3);
    }
}
