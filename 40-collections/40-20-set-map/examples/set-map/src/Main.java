import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;

// 40.20 Set e Map · gli esempi della lezione
public class Main {

    public static void main(String[] args) {

        // --- 1. Set: niente doppioni ---
        System.out.println("=== Set ===");
        Set<String> citta = new HashSet<>();
        citta.add("Roma");
        citta.add("Milano");
        citta.add("Napoli");
        boolean aggiunta = citta.add("Roma");   // c'è già: false
        System.out.println(aggiunta);
        System.out.println(citta.size());
        System.out.println(citta);
        System.out.println("Napoli? " + citta.contains("Napoli"));

        for (String c : citta) {
            System.out.println(c);
        }

        // --- 2. Tre implementazioni e i metodi di Java 21 ---
        System.out.println("\n=== Implementazioni ===");
        Set<String> hash = new HashSet<>();
        Set<String> linked = new LinkedHashSet<>();
        Set<String> tree = new TreeSet<>();
        for (String c : new String[] { "Torino", "Bari", "Milano", "Bari" }) {
            hash.add(c);
            linked.add(c);
            tree.add(c);
        }
        System.out.println("HashSet:       " + hash);
        System.out.println("LinkedHashSet: " + linked);
        System.out.println("TreeSet:       " + tree);

        TreeSet<String> ordinate = new TreeSet<>(tree);
        System.out.println(ordinate.getFirst() + " ... " + ordinate.getLast());
        System.out.println(ordinate.reversed());

        // --- 3. Togliere i doppioni da una lista ---
        System.out.println("\n=== Doppioni ===");
        List<Integer> estratti = List.of(7, 3, 7, 9, 3, 1);
        Set<Integer> unici = new LinkedHashSet<>(estratti);
        List<Integer> senzaDoppioni = new ArrayList<>(unici);
        System.out.println(estratti + " -> " + senzaDoppioni);

        // --- 4. Map: chiave e valore ---
        System.out.println("\n=== Map ===");
        Map<String, Integer> prezzi = new HashMap<>();
        prezzi.put("Margherita", 5);
        prezzi.put("Diavola", 7);
        prezzi.put("Capricciosa", 8);
        System.out.println(prezzi.get("Diavola"));
        System.out.println(prezzi.get("Marinara"));

        Integer vecchio = prezzi.put("Margherita", 6);   // sostituisce
        System.out.println(vecchio + " -> " + prezzi.get("Margherita"));
        System.out.println(prezzi.getOrDefault("Marinara", 0));

        for (Map.Entry<String, Integer> e : prezzi.entrySet()) {
            System.out.println(e.getKey() + ": " + e.getValue() + " euro");
        }

        // --- 5. Map ordinate e Java 21 ---
        System.out.println("\n=== Implementazioni ===");
        Map<String, Integer> inOrdine = new LinkedHashMap<>();
        TreeMap<String, Integer> alfabetico = new TreeMap<>();
        for (String p : new String[] { "Diavola", "Capricciosa", "Margherita" }) {
            inOrdine.put(p, prezzi.get(p));
            alfabetico.put(p, prezzi.get(p));
        }
        System.out.println("LinkedHashMap: " + inOrdine);
        System.out.println("TreeMap:       " + alfabetico);
        System.out.println(alfabetico.firstEntry() + " ... " + alfabetico.lastEntry());

        // --- 6. equals e hashCode ---
        System.out.println("\n=== equals e hashCode ===");
        Set<Studente> iscritti = new HashSet<>();
        iscritti.add(new Studente("Alice", "2SW"));
        iscritti.add(new Studente("Alice", "2SW"));
        System.out.println(iscritti.size());
        System.out.println(iscritti.contains(new Studente("Alice", "2SW")));

        Map<Studente, Integer> voti = new HashMap<>();
        voti.put(new Studente("Bob", "2SW"), 8);
        System.out.println(voti.get(new Studente("Bob", "2SW")));

        // --- 7. Contare e raggruppare ---
        System.out.println("\n=== Contare ===");
        String[] ordini = { "Diavola", "Margherita", "Diavola", "Marinara", "Diavola" };
        Map<String, Integer> conteggio = new TreeMap<>();
        for (String p : ordini) {
            conteggio.put(p, conteggio.getOrDefault(p, 0) + 1);
        }
        System.out.println(conteggio);

        System.out.println("\n=== Raggruppare ===");
        String[][] tavoli = { { "3", "Diavola" }, { "5", "Margherita" }, { "3", "Marinara" } };
        Map<String, List<String>> perTavolo = new TreeMap<>();
        for (String[] t : tavoli) {
            String tavolo = t[0];
            if (!perTavolo.containsKey(tavolo)) {
                perTavolo.put(tavolo, new ArrayList<>());
            }
            perTavolo.get(tavolo).add(t[1]);
        }
        System.out.println(perTavolo);

        // --- 8. Togliere mentre si scorre ---
        System.out.println("\n=== Iterator ===");
        Iterator<Map.Entry<String, Integer>> it = conteggio.entrySet().iterator();
        while (it.hasNext()) {
            if (it.next().getValue() < 2) {
                it.remove();
            }
        }
        System.out.println(conteggio);
    }
}
