public final class Bonifico extends Pagamento {

    public Bonifico(double importo) {
        super(importo);
    }

    @Override
    public String tipo() {
        return "Bonifico";
    }

    @Override
    public double commissione() {
        // Costo fisso
        return 1.5;
    }
}
