public class Rettangolo {

    private double base;
    private double altezza;

    // Il costruttore passa dai setter: la validazione sta in un punto solo
    public Rettangolo(double base, double altezza) {
        setBase(base);
        setAltezza(altezza);
    }

    public double getBase() {
        return base;
    }

    public double getAltezza() {
        return altezza;
    }

    public void setBase(double base) {
        if (base > 0) {
            this.base = base;
        } else {
            System.out.println("Base non valida: " + base);
        }
    }

    public void setAltezza(double altezza) {
        if (altezza > 0) {
            this.altezza = altezza;
        } else {
            System.out.println("Altezza non valida: " + altezza);
        }
    }

    public double calcolaArea() {
        return base * altezza;
    }

    public double calcolaPerimetro() {
        return 2 * (base + altezza);
    }

    public boolean isQuadrato() {
        return base == altezza;
    }

    public String toString() {
        return "Rettangolo[base=" + base + ", altezza=" + altezza + "]";
    }
}
