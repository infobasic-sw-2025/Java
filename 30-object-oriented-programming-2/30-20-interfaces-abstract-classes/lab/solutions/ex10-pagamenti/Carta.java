public final class Carta extends Pagamento {
    private String circuito;

    public Carta(double importo, String circuito) {
        super(importo);
        this.circuito = circuito;
    }

    @Override
    public String tipo() {
        return "Carta " + circuito;
    }

    @Override
    public double commissione() {
        // 2% dell'importo
        return getImporto() * 2 / 100;
    }
}
