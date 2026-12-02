public class Main {
    public static void main(String[] args) {
        Pagamento[] incassi = {
            new Contanti(20.0),
            new Carta(50.0, "Visa"),
            new Bonifico(200.0)
        };

        double totale = 0;
        double commissioni = 0;
        for (Pagamento p : incassi) {
            System.out.println(p);
            totale += p.totale();
            commissioni += p.commissione();
        }
        System.out.println("Totale incassato: " + totale + " EUR");
        System.out.println("Di cui commissioni: " + commissioni + " EUR");
    }
}
