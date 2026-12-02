// Esercizio 10 · Abbonamenti della palestra: metodo o switch?
public class Main {
    public static void main(String[] args) {
        Abbonamento[] iscritti = {
            new Mensile("Anna"),
            new Annuale("Marco"),
            new Ingressi("Giulia", 10),
            new Giornaliero("Luca")
        };

        for (Abbonamento a : iscritti) {
            System.out.println(String.format("%-7s %-26s metodo %6.2f, switch %6.2f",
                    a.getIntestatario(), descrizione(a), a.prezzo(), prezzoConSwitch(a)));
        }
    }

    // Modo 2: il calcolo sta fuori dalle classi, in un solo posto
    public static double prezzoConSwitch(Abbonamento a) {
        return switch (a) {
            case Mensile m -> 45;
            case Annuale an -> 400;
            case Ingressi i -> i.getNumero() * 8;
            case Giornaliero g -> 10;
        };
    }

    public static String descrizione(Abbonamento a) {
        return switch (a) {
            case Mensile m -> "mensile";
            case Annuale an -> "annuale";
            case Ingressi i -> "carnet da " + i.getNumero() + " ingressi";
            case Giornaliero g -> "giornaliero";
        };
    }
}
