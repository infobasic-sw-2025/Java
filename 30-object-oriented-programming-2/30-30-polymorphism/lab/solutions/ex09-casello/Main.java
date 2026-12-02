// Esercizio 9 · Casello autostradale
public class Main {
    public static void main(String[] args) {
        int km = 120;
        Veicolo[] coda = {
            new Auto("AB123CD"),
            new Moto("EF456GH"),
            new Camion("IL789MN", 3),
            new Furgone("OP012QR"),
            new Camion("ST345UV", 5)
        };

        double incasso = 0;
        for (Veicolo v : coda) {
            double p = pedaggio(v, km);
            System.out.println(String.format("%-8s %-8s %6.2f EUR", v.getTarga(), categoria(v), p));
            incasso += p;
        }
        System.out.println(String.format("Incasso per %d km: %.2f EUR", km, incasso));
    }

    // Veicolo è sealed: i case coprono tutti i tipi, il default non serve
    public static double pedaggio(Veicolo v, int km) {
        return switch (v) {
            case Auto a -> km * 0.07;
            case Moto m -> km * 0.05;
            case Furgone f -> km * 0.09;
            case Camion c -> km * 0.04 * c.getAssi();
        };
    }

    public static String categoria(Veicolo v) {
        return switch (v) {
            case Auto a -> "auto";
            case Moto m -> "moto";
            case Furgone f -> "furgone";
            case Camion c -> "camion";
        };
    }
}
