// Esercizio 12 · Scontrino del supermercato
public class Main {
    public static void main(String[] args) {
        Scontrino s = new Scontrino(10);
        s.aggiungi(new ProdottoAPezzo("Latte", 1.50, 2));
        s.aggiungi(new ProdottoAPeso("Mele", 2.40, 1250));
        s.aggiungi(new ProdottoInOfferta("Yogurt", 0.90, 6));
        s.aggiungi(new ProdottoAPeso("Parmigiano", 22.00, 350));
        s.aggiungi(new ProdottoInOfferta("Biscotti", 2.50, 4));
        s.aggiungi(new ProdottoAPezzo("Pane", 3.20, 1));
        s.stampa();
    }
}
