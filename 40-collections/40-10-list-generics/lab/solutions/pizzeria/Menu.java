import java.util.ArrayList;
import java.util.List;

// Progetto Pizzeria · il menù: una sola lista con prodotti di tutti i tipi
public class Menu {

    private static final List<String> SEZIONI = List.of("Pizze", "Topping", "Drink", "Franchising");

    private List<MenuItem> voci = new ArrayList<>();

    public void aggiungi(MenuItem voce) {
        voci.add(voce);
    }

    public void stampa() {
        for (String sezione : SEZIONI) {
            System.out.println("== " + sezione + " ==");
            for (MenuItem voce : voci) {
                if (voce.sezione().equals(sezione)) {
                    System.out.println(voce.rigaMenu());   // polimorfismo
                }
            }
            System.out.println();
        }
    }

    // i prodotti con le calorie sotto un massimo; il franchising non ha calorie
    public List<ProdottoAlimentare> sottoLeCalorie(int massimo) {
        List<ProdottoAlimentare> risultato = new ArrayList<>();
        for (MenuItem voce : voci) {
            if (voce instanceof ProdottoAlimentare p && p.getCalorie() <= massimo) {
                risultato.add(p);
            }
        }
        return risultato;
    }

    // le voci che contengono un pezzo di nome, senza badare a maiuscole e minuscole
    public List<MenuItem> cerca(String testo) {
        List<MenuItem> risultato = new ArrayList<>();
        for (MenuItem voce : voci) {
            if (voce.getNome().toLowerCase().contains(testo.toLowerCase())) {
                risultato.add(voce);
            }
        }
        return risultato;
    }
}
