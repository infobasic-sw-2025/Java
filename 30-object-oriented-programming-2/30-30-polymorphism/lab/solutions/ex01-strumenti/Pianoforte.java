// Esercizio 1 · Strumenti musicali
public class Pianoforte extends Strumento {

    public Pianoforte() {
        super("Pianoforte");
    }

    @Override
    public String suona() {
        return "Plin plon";
    }
}
