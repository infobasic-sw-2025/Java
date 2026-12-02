// Esercizio 11 · Mediateca della scuola
public class Main {
    public static void main(String[] args) {
        Mediateca m = new Mediateca(6);
        Articolo[] nuovi = {
            new Libro("L1", "Il barone rampante", "Calvino"),
            new Libro("L2", "Le città invisibili", "Calvino"),
            new Libro("L3", "La coscienza di Zeno", "Svevo"),
            new Rivista("R1", "Focus", 412),
            new Film("F1", "Nuovo Cinema Paradiso", 155),
            new Film("F2", "La vita è bella", 116),
            new Rivista("R2", "Wired", 98)
        };
        for (Articolo a : nuovi) {
            if (!m.aggiungi(a)) {
                System.out.println(a.getCodice() + " non aggiunto: catalogo pieno");
            }
        }

        System.out.println("Catalogo:");
        m.stampaCatalogo();
        m.riepilogo();
        System.out.println("---");

        String[] codici = { "L1", "R1", "F2", "L3" };
        int[] giorni = { 35, 5, 6, 30 };
        double totale = 0;
        for (int i = 0; i < codici.length; i++) {
            Articolo a = m.trova(codici[i]);
            double p = Mediateca.penale(a, giorni[i]);
            System.out.println(String.format("%s restituito dopo %d giorni (prestito %d): penale %.2f EUR",
                    a.getCodice(), giorni[i], Mediateca.giorniPrestito(a), p));
            totale += p;
        }
        System.out.println(String.format("Penali totali: %.2f EUR", totale));
        System.out.println("---");

        m.cercaAutore("Calvino");
    }
}
