import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

// Progetto Pizzeria · un ordine al tavolo: una lista di MenuItem qualsiasi
public class Ordine {

    private int tavolo;
    private List<MenuItem> voci = new ArrayList<>();

    public Ordine(int tavolo) {
        this.tavolo = tavolo;
    }

    public void aggiungi(MenuItem voce) {
        voci.add(voce);
    }

    // toglie la prima voce con quel nome; restituisce false se non c'è
    public boolean togli(String nome) {
        Iterator<MenuItem> it = voci.iterator();
        while (it.hasNext()) {
            if (it.next().getNome().equals(nome)) {
                it.remove();
                return true;
            }
        }
        return false;
    }

    public int totale() {
        int totale = 0;
        for (MenuItem voce : voci) {
            totale += voce.getPrezzo();
        }
        return totale;
    }

    public void stampa() {
        System.out.println("Ordine tavolo " + tavolo + " (" + voci.size() + " voci)");
        for (MenuItem voce : voci) {
            System.out.println("- " + voce.getNome() + ": " + Prezzi.euro(voce.getPrezzo()));
        }
        System.out.println("Totale: " + Prezzi.euro(totale()));
    }
}
