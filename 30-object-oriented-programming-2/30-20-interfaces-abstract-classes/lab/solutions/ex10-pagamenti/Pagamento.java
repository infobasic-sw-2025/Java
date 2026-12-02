// sealed: solo le tre classi elencate in permits possono estendere Pagamento
public sealed abstract class Pagamento permits Contanti, Carta, Bonifico {
    private double importo;

    public Pagamento(double importo) {
        this.importo = importo;
    }

    public double getImporto() {
        return importo;
    }

    public abstract String tipo();

    public abstract double commissione();

    public double totale() {
        return importo + commissione();
    }

    @Override
    public String toString() {
        return tipo() + ": " + importo + " + " + commissione() + " = " + totale() + " EUR";
    }
}
