// Esercizio 8 · Battaglia navale
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;

public class Main {
    public static void main(String[] args) {
        // Chiave: la casella; valore: la nave che la occupa
        Map<Casella, String> flotta = new HashMap<>();
        flotta.put(new Casella('B', 2), "incrociatore");
        flotta.put(new Casella('B', 3), "incrociatore");
        flotta.put(new Casella('B', 4), "incrociatore");
        flotta.put(new Casella('D', 1), "sottomarino");
        flotta.put(new Casella('E', 4), "cacciatorpediniere");
        flotta.put(new Casella('E', 5), "cacciatorpediniere");
        System.out.println("Caselle occupate: " + flotta.size());

        String[] tiri = { "B3", "A1", "D1", "B3", "B2", "E5", "B4", "C2" };
        Set<Casella> sparati = new HashSet<>();
        int aSegno = 0;
        for (String t : tiri) {
            // Ogni tiro è un oggetto nuovo: lo trovano solo equals e hashCode
            Casella c = new Casella(t);
            if (!sparati.add(c)) {
                System.out.println(c + ": già sparato");
            } else if (flotta.containsKey(c)) {
                String nave = flotta.remove(c);
                aSegno++;
                if (flotta.containsValue(nave)) {
                    System.out.println(c + ": colpito (" + nave + ")");
                } else {
                    System.out.println(c + ": colpito e affondato (" + nave + ")");
                }
            } else {
                System.out.println(c + ": acqua");
            }
        }
        System.out.println("Tiri: " + tiri.length + ", caselle diverse: " + sparati.size() + ", a segno: " + aSegno);
        System.out.println("Caselle ancora da colpire: " + flotta.size());
        System.out.println("Navi a galla: " + new TreeSet<>(flotta.values()));
    }
}
