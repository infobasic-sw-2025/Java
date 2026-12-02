// Esercizio 2 · Iscrizioni al torneo
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.TreeSet;

public class Main {
    public static void main(String[] args) {
        String[] iscrizioni = { "Marco", "Giulia", "Luca", "Anna", "Giulia", "Sofia", "Luca", "Elena" };

        Set<String> hash = new HashSet<>();
        // Per usare getFirst, getLast e reversed serve il tipo LinkedHashSet o TreeSet
        LinkedHashSet<String> perArrivo = new LinkedHashSet<>();
        TreeSet<String> alfabetico = new TreeSet<>();
        for (String nome : iscrizioni) {
            hash.add(nome);
            perArrivo.add(nome);
            alfabetico.add(nome);
        }
        System.out.println("HashSet:       " + hash);
        System.out.println("LinkedHashSet: " + perArrivo);
        System.out.println("TreeSet:       " + alfabetico);
        System.out.println("Iscrizioni: " + iscrizioni.length + ", iscritti: " + perArrivo.size());

        // Metodi di Java 21
        System.out.println("Primo arrivato: " + perArrivo.getFirst() + ", ultimo: " + perArrivo.getLast());
        System.out.println("Primo in ordine alfabetico: " + alfabetico.getFirst() + ", ultimo: " + alfabetico.getLast());
        System.out.println("Dall'ultimo arrivato: " + perArrivo.reversed());

        // Luca si ritira
        hash.remove("Luca");
        perArrivo.remove("Luca");
        alfabetico.remove("Luca");
        System.out.println("Dopo il ritiro di Luca: " + hash.size() + " " + perArrivo.size() + " " + alfabetico.size());

        // Niente indice: si numera con un contatore
        int i = 1;
        for (String nome : alfabetico) {
            System.out.println(i + ". " + nome);
            i++;
        }
    }
}
