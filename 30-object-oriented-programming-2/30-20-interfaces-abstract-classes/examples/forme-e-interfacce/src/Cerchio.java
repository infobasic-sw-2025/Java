public class Cerchio extends Forma {

    private final double raggio;

    public Cerchio(String colore, double raggio) {
        super(colore);
        if (raggio <= 0) {
            throw new IllegalArgumentException("Il raggio deve essere positivo: " + raggio);
        }
        this.raggio = raggio;
    }

    @Override
    public double area() {
        return Math.PI * raggio * raggio;
    }
}
