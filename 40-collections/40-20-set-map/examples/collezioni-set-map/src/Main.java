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

public class Main {

    public static void main(String[] args) {
        insiemi();
        implementazioniDiSet();
        togliereIDoppioni();
        Map<String, Integer> prezzi = mappe();
        implementazioniDiMap(prezzi);
        equalsEHashCode();
        Map<String, Integer> conteggio = contare();
        raggruppare();
        togliereMentreSiScorre(conteggio);
    }

    private static void insiemi() {
        titolo("Set");
        Set<String> citta = new HashSet<>();
        citta.add("Roma");
        citta.add("Milano");
        citta.add("Napoli");
        System.out.println(citta.add("Roma"));
        System.out.println(citta.size());
        System.out.println(citta);
        System.out.println("Napoli? " + citta.contains("Napoli"));
        for (String nome : citta) {
            System.out.println(nome);
        }
    }

    private static void implementazioniDiSet() {
        titolo("Implementazioni");
        Set<String> hash = new HashSet<>();
        Set<String> linked = new LinkedHashSet<>();
        TreeSet<String> tree = new TreeSet<>();
        for (String citta : new String[] { "Torino", "Bari", "Milano", "Bari" }) {
            hash.add(citta);
            linked.add(citta);
            tree.add(citta);
        }
        System.out.println("HashSet:       " + hash);
        System.out.println("LinkedHashSet: " + linked);
        System.out.println("TreeSet:       " + tree);
        System.out.println(tree.getFirst() + " ... " + tree.getLast());
        System.out.println(tree.reversed());
    }

    private static void togliereIDoppioni() {
        titolo("Doppioni");
        List<Integer> estratti = List.of(7, 3, 7, 9, 3, 1);
        List<Integer> senzaDoppioni = new ArrayList<>(new LinkedHashSet<>(estratti));
        System.out.println(estratti + " -> " + senzaDoppioni);
    }

    private static Map<String, Integer> mappe() {
        titolo("Map");
        Map<String, Integer> prezzi = new HashMap<>();
        prezzi.put("Margherita", 5);
        prezzi.put("Diavola", 7);
        prezzi.put("Capricciosa", 8);
        System.out.println(prezzi.get("Diavola"));
        System.out.println(prezzi.get("Marinara"));

        Integer vecchioPrezzo = prezzi.put("Margherita", 6);
        System.out.println(vecchioPrezzo + " -> " + prezzi.get("Margherita"));
        System.out.println(prezzi.getOrDefault("Marinara", 0));

        for (Map.Entry<String, Integer> voce : prezzi.entrySet()) {
            System.out.println(voce.getKey() + ": " + voce.getValue() + " euro");
        }
        return prezzi;
    }

    private static void implementazioniDiMap(Map<String, Integer> prezzi) {
        titolo("Implementazioni");
        Map<String, Integer> inOrdine = new LinkedHashMap<>();
        TreeMap<String, Integer> alfabetico = new TreeMap<>();
        for (String pizza : new String[] { "Diavola", "Capricciosa", "Margherita" }) {
            inOrdine.put(pizza, prezzi.get(pizza));
            alfabetico.put(pizza, prezzi.get(pizza));
        }
        System.out.println("LinkedHashMap: " + inOrdine);
        System.out.println("TreeMap:       " + alfabetico);
        System.out.println(alfabetico.firstEntry() + " ... " + alfabetico.lastEntry());
    }

    private static void equalsEHashCode() {
        titolo("equals e hashCode");
        Set<Studente> iscritti = new HashSet<>();
        iscritti.add(new Studente("Alice", "2SW"));
        iscritti.add(new Studente("Alice", "2SW"));
        System.out.println(iscritti.size());
        System.out.println(iscritti.contains(new Studente("Alice", "2SW")));

        Map<Studente, Integer> voti = new HashMap<>();
        voti.put(new Studente("Bob", "2SW"), 8);
        System.out.println(voti.get(new Studente("Bob", "2SW")));
    }

    private static Map<String, Integer> contare() {
        titolo("Contare");
        String[] ordini = { "Diavola", "Margherita", "Diavola", "Marinara", "Diavola" };
        Map<String, Integer> conteggio = new TreeMap<>();
        for (String pizza : ordini) {
            conteggio.put(pizza, conteggio.getOrDefault(pizza, 0) + 1);
        }
        System.out.println(conteggio);
        return conteggio;
    }

    private static void raggruppare() {
        titolo("Raggruppare");
        String[][] ordiniPerTavolo = { { "3", "Diavola" }, { "5", "Margherita" }, { "3", "Marinara" } };
        Map<String, List<String>> perTavolo = new TreeMap<>();
        for (String[] ordine : ordiniPerTavolo) {
            String tavolo = ordine[0];
            if (!perTavolo.containsKey(tavolo)) {
                perTavolo.put(tavolo, new ArrayList<>());
            }
            perTavolo.get(tavolo).add(ordine[1]);
        }
        System.out.println(perTavolo);
    }

    private static void togliereMentreSiScorre(Map<String, Integer> conteggio) {
        titolo("Iterator");
        Iterator<Map.Entry<String, Integer>> iteratore = conteggio.entrySet().iterator();
        while (iteratore.hasNext()) {
            if (iteratore.next().getValue() < 2) {
                iteratore.remove();
            }
        }
        System.out.println(conteggio);
    }

    private static void titolo(String testo) {
        System.out.println();
        System.out.println("=== " + testo + " ===");
    }
}
