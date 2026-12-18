public class Rettangolo extends Forma {

    private final double base;
    private final double altezza;

    public Rettangolo(String colore, double base, double altezza) {
        super(colore);
        if (base <= 0 || altezza <= 0) {
            throw new IllegalArgumentException("Base e altezza devono essere positive");
        }
        this.base = base;
        this.altezza = altezza;
    }

    @Override
    public double area() {
        return base * altezza;
    }
}
