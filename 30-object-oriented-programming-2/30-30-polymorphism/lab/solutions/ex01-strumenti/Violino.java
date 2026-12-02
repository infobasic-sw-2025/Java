// Esercizio 1 · Strumenti musicali
// Aggiunto dopo: Main e provaStrumento non cambiano
public class Violino extends Strumento {

    public Violino() {
        super("Violino");
    }

    @Override
    public String suona() {
        return "Iii iii";
    }
}
