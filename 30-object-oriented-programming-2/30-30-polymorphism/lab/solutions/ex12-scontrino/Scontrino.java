// Esercizio 12 · Scontrino del supermercato
public class Scontrino {
    private Prodotto[] righe;
    private int quante;

    public Scontrino(int maxRighe) {
        righe = new Prodotto[maxRighe];
    }

    public boolean aggiungi(Prodotto p) {
        if (quante == righe.length) {
            return false;
        }
        righe[quante] = p;
        quante++;
        return true;
    }

    // Polimorfismo: ogni prodotto calcola il suo prezzo
    public double totale() {
        double totale = 0;
        for (int i = 0; i < quante; i++) {
            totale += righe[i].prezzo();
        }
        return totale;
    }

    // instanceof: risparmio() c'è solo nei prodotti in offerta
    public double risparmio() {
        double risparmio = 0;
        for (int i = 0; i < quante; i++) {
            if (righe[i] instanceof ProdottoInOfferta o) {
                risparmio += o.risparmio();
            }
        }
        return risparmio;
    }

    // switch sui tipi: il formato della riga è una scelta dello scontrino, non del prodotto
    public static String dettaglio(Prodotto p) {
        return switch (p) {
            case ProdottoAPezzo pz -> String.format("%d x %.2f", pz.getQuantita(), pz.getPrezzoUnitario());
            case ProdottoAPeso ps -> String.format("%.3f kg x %.2f/kg", ps.getGrammi() / 1000.0, ps.getPrezzoKg());
            case ProdottoInOfferta o -> String.format("%d x %.2f (3x2)", o.getQuantita(), o.getPrezzoUnitario());
        };
    }

    public void stampa() {
        for (int i = 0; i < quante; i++) {
            Prodotto p = righe[i];
            System.out.println(String.format("%-12s %-20s %6.2f", p.getNome(), dettaglio(p), p.prezzo()));
        }
        System.out.println("----------------------------------------");
        System.out.println(String.format("%-33s %6.2f", "TOTALE EUR", totale()));
        if (risparmio() > 0) {
            System.out.println(String.format("Con le offerte risparmi %.2f EUR", risparmio()));
        }
    }
}
