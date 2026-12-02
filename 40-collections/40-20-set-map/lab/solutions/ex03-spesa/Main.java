// Esercizio 3 · Lista della spesa
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

public class Main {
    public static void main(String[] args) {
        List<String> spesa = new ArrayList<>(List.of("latte", "pane", "uova", "latte", "mele", "pane", "caffè", "latte"));
        System.out.println("Spesa: " + spesa);

        // Il LinkedHashSet toglie i doppioni e tiene l'ordine di inserimento
        Set<String> unici = new LinkedHashSet<>(spesa);
        List<String> senzaDoppioni = new ArrayList<>(unici);
        System.out.println("Senza doppioni: " + senzaDoppioni);
        System.out.println("Tolti " + (spesa.size() - senzaDoppioni.size()) + " doppioni");
        System.out.println("In ordine alfabetico: " + new TreeSet<>(spesa));

        // Set.of crea un set che non si può modificare
        Set<String> dispensa = Set.of("pane", "caffè", "sale");
        List<String> daComprare = new ArrayList<>();
        for (String prodotto : senzaDoppioni) {
            if (!dispensa.contains(prodotto)) {
                daComprare.add(prodotto);
            }
        }
        System.out.println("Da comprare: " + daComprare);

        // dispensa.add("zucchero");                    // UnsupportedOperationException
        // Set<String> doppia = Set.of("sale", "olio", "sale"); // IllegalArgumentException

        // Copia modificabile
        Set<String> nuovaDispensa = new TreeSet<>(dispensa);
        nuovaDispensa.add("zucchero");
        System.out.println("Nuova dispensa: " + nuovaDispensa);
        System.out.println("Dispensa di Set.of: " + dispensa.size() + " prodotti");
    }
}
