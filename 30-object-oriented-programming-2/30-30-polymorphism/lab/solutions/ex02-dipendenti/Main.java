// Esercizio 2 · Buste paga
public class Main {
    public static void main(String[] args) {
        Dipendente[] personale = {
            new Manager("Laura", 2800),
            new Programmatore("Marco", 2000, 10),
            new Programmatore("Sara", 2100, 0),
            new Stagista("Luca", 800)
        };

        for (Dipendente d : personale) {
            stampaBusta(d);
        }
        System.out.println(String.format("Totale stipendi: %.2f EUR", totaleStipendi(personale)));
    }

    public static void stampaBusta(Dipendente d) {
        // calcolaStipendio() è quello della classe reale di d
        System.out.println(String.format("%-6s %-14s %8.2f EUR",
                d.getNome(), d.ruolo(), d.calcolaStipendio()));
    }

    public static double totaleStipendi(Dipendente[] personale) {
        double totale = 0;
        for (Dipendente d : personale) {
            totale += d.calcolaStipendio();
        }
        return totale;
    }
}
