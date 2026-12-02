// final: la gerarchia si ferma qui
public final class Contanti extends Pagamento {

    public Contanti(double importo) {
        super(importo);
    }

    @Override
    public String tipo() {
        return "Contanti";
    }

    @Override
    public double commissione() {
        return 0;
    }
}
