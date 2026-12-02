// Esercizio 9 · Trova l'errore (versioni corrette dei frammenti)
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;

public class Main {
    public static void main(String[] args) {
        // Frammento 1: un Set non ha indice, si usa contains o un for-each
        Set<String> sigle = new HashSet<>();
        sigle.add("TO");
        System.out.println(sigle.contains("TO"));

        // Frammento 2: una Map si scorre con keySet(), values() o entrySet()
        Map<String, Integer> eta = new HashMap<>();
        eta.put("Anna", 16);
        for (Map.Entry<String, Integer> e : eta.entrySet()) {
            System.out.println(e.getKey() + " " + e.getValue());
        }

        // Frammento 3: Set.of non accetta doppioni
        Set<String> colori = Set.of("rosso", "verde");
        System.out.println(colori.size());

        // Frammento 4: per modificare serve una copia
        Map<String, Integer> voti = new HashMap<>(Map.of("Anna", 8, "Luca", 7));
        voti.put("Sara", 9);
        System.out.println(voti.size());

        // Frammento 5: getOrDefault invece di get
        Map<String, Integer> giacenze = new HashMap<>();
        giacenze.put("penne", 40);
        int quaderni = giacenze.getOrDefault("quaderni", 0);
        System.out.println(quaderni);

        // Frammento 6: si rimuove con l'Iterator
        Set<Integer> numeri = new TreeSet<>(Set.of(1, 2, 3, 4, 5, 6));
        Iterator<Integer> it = numeri.iterator();
        while (it.hasNext()) {
            if (it.next() % 2 == 0) {
                it.remove();
            }
        }
        System.out.println(numeri);

        // Frammento 7: equals(Object) con @Override
        Set<Tessera> tessere = new HashSet<>();
        tessere.add(new Tessera(105));
        tessere.add(new Tessera(105));
        System.out.println(tessere.size());
    }
}
