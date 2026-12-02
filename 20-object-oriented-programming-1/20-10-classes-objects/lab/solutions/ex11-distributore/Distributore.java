public class Distributore {

    private Prodotto[] prodotti;

    // Le posizioni non caricate restano a null
    public Distributore(int posizioni) {
        this.prodotti = new Prodotto[posizioni];
    }

    public void carica(int posizione, Prodotto prodotto) {
        if (posizione >= 0 && posizione < prodotti.length) {
            prodotti[posizione] = prodotto;
        } else {
            System.out.println("Posizione non valida: " + posizione);
        }
    }

    public void mostraProdotti() {
        for (int i = 0; i < prodotti.length; i++) {
            if (prodotti[i] == null) {
                System.out.println(i + ": vuota");
            } else {
                System.out.println(i + ": " + prodotti[i]);
            }
        }
    }

    // Restituisce il resto; se l'acquisto non va a buon fine restituisce tutto il denaro
    public double acquista(int posizione, double denaro) {
        if (posizione < 0 || posizione >= prodotti.length || prodotti[posizione] == null) {
            System.out.println("Nessun prodotto in posizione " + posizione);
            return denaro;
        }
        Prodotto p = prodotti[posizione];
        if (!p.isDisponibile()) {
            System.out.println(p.getNome() + " esaurito");
            return denaro;
        }
        if (denaro < p.getPrezzo()) {
            System.out.println("Denaro insufficiente per " + p.getNome());
            return denaro;
        }
        p.vendi();
        System.out.println("Erogato: " + p.getNome());
        return denaro - p.getPrezzo();
    }
}
