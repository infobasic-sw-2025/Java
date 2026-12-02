// Esercizio 1 · Strumenti musicali
public class Main {
    public static void main(String[] args) {
        // Riferimento Strumento, oggetto Chitarra: si esegue suona() di Chitarra
        Strumento s = new Chitarra(6);
        System.out.println(s.suona());
        System.out.println("---");

        Strumento[] orchestra = {
            new Chitarra(12),
            new Pianoforte(),
            new Batteria(),
            new Violino()
        };
        for (Strumento st : orchestra) {
            provaStrumento(st);
        }
    }

    // Accetta qualsiasi Strumento, anche quelli che verranno scritti dopo
    public static void provaStrumento(Strumento s) {
        System.out.println(s.getNome() + ": " + s.suona());
    }
}
