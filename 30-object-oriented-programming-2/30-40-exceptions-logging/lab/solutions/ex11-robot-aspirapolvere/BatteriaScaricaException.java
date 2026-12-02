// Esercizio 11 · Il robot aspirapolvere
// Unchecked: chi usa il robot dovrebbe controllare la batteria prima
public class BatteriaScaricaException extends RuntimeException {

    public BatteriaScaricaException(String stanza, int minuti, int batteria) {
        super("Batteria al " + batteria + "%, non basta per " + stanza + " (" + minuti + " minuti)");
    }
}
