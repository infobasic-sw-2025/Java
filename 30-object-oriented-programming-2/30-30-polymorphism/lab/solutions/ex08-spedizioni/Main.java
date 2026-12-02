// Esercizio 8 · Spedizioni: switch sui tipi
public class Main {
    public static void main(String[] args) {
        Spedizione[] ordini = {
            new Standard("S-01", 2.0),
            new Express("E-01", 1.5),
            new Internazionale("I-01", 3.0, "Francia"),
            new Standard("S-02", 10.0),
            new RitiroInNegozio("R-01", 4.0)
        };

        double totale = 0;
        for (Spedizione s : ordini) {
            System.out.println(String.format("%-5s %5.1f kg %7.2f EUR  %s",
                    s.getCodice(), s.getPesoKg(), costo(s), consegna(s)));
            totale += costo(s);
        }
        System.out.println(String.format("Totale spedizioni: %.2f EUR", totale));
    }

    // switch sui tipi: ogni case controlla il tipo e dà la variabile già convertita
    public static double costo(Spedizione s) {
        return switch (s) {
            case Standard st -> 5 + st.getPesoKg() * 1;
            case Express e -> 10 + e.getPesoKg() * 2;
            case Internazionale i -> 20 + i.getPesoKg() * 3;
            // Spedizione non è sealed: il compilatore chiede il default
            default -> 0;
        };
    }

    public static String consegna(Spedizione s) {
        return switch (s) {
            case Standard st -> "3-5 giorni";
            case Express e -> "24 ore";
            case Internazionale i -> "7-10 giorni, " + i.getPaese();
            default -> "nessuna consegna";
        };
    }
}
