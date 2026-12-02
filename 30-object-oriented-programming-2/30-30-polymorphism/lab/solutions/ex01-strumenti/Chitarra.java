// Esercizio 1 · Strumenti musicali
public class Chitarra extends Strumento {
    private int corde;

    public Chitarra(int corde) {
        super("Chitarra");
        this.corde = corde;
    }

    @Override
    public String suona() {
        return "Dlen dlen (" + corde + " corde)";
    }
}
