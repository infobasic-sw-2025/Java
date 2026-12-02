// Esercizio 1 · Strumenti musicali
public class Batteria extends Strumento {

    public Batteria() {
        super("Batteria");
    }

    @Override
    public String suona() {
        return "Tum tum tss!";
    }
}
