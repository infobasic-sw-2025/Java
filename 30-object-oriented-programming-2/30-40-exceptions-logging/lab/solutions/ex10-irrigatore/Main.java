// Esercizio 10 · L'irrigatore del giardino
public class Main {
    public static void main(String[] args) {
        Irrigatore orto = new Irrigatore("orto");
        orto.avvia(20);
        orto.avvia(90);
        orto.avvia(0);
        System.out.println("Minuti totali: " + orto.getMinutiTotali());
    }
}
