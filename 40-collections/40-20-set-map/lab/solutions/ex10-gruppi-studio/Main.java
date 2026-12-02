// Esercizio 10 · Gruppi di studio
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;

public class Main {
    public static void main(String[] args) {
        String[] iscrizioni = {
            "Anna:matematica", "Luca:inglese", "Sara:matematica", "Marco:storia", "Anna:inglese",
            "Luca:matematica", "Elena:fisica", "Sara:inglese", "Anna:storia"
        };

        Map<String, List<String>> perMateria = new TreeMap<>();
        Map<String, Integer> materiePerStudente = new TreeMap<>();
        Set<String> studenti = new TreeSet<>();
        for (String riga : iscrizioni) {
            String[] parti = riga.split(":");
            String nome = parti[0];
            String materia = parti[1];

            // Raggruppare: la lista si crea la prima volta che serve
            if (!perMateria.containsKey(materia)) {
                perMateria.put(materia, new ArrayList<>());
            }
            perMateria.get(materia).add(nome);

            // Contare
            materiePerStudente.put(nome, materiePerStudente.getOrDefault(nome, 0) + 1);
            studenti.add(nome);
        }

        System.out.println("Gruppi:");
        for (Map.Entry<String, List<String>> e : perMateria.entrySet()) {
            System.out.println("  " + e.getKey() + ": " + e.getValue());
        }
        System.out.println("Studenti: " + studenti);
        System.out.println("Materie per studente: " + materiePerStudente);

        String piuIscritto = null;
        int max = 0;
        for (Map.Entry<String, Integer> e : materiePerStudente.entrySet()) {
            if (e.getValue() > max) {
                max = e.getValue();
                piuIscritto = e.getKey();
            }
        }
        System.out.println("Più iscrizioni: " + piuIscritto + " (" + max + " materie)");

        // Un gruppo con un solo studente si annulla: rimozione con l'Iterator delle coppie
        Iterator<Map.Entry<String, List<String>>> it = perMateria.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<String, List<String>> e = it.next();
            if (e.getValue().size() < 2) {
                System.out.println("Annullato " + e.getKey() + " (solo " + e.getValue().getFirst() + ")");
                it.remove();
            }
        }
        System.out.println("Gruppi confermati: " + perMateria);

        Set<String> conGruppo = new HashSet<>();
        for (List<String> gruppo : perMateria.values()) {
            for (String nome : gruppo) {
                conGruppo.add(nome);
            }
        }
        List<String> senzaGruppo = new ArrayList<>();
        for (String nome : studenti) {
            if (!conGruppo.contains(nome)) {
                senzaGruppo.add(nome);
            }
        }
        System.out.println("Senza gruppo: " + senzaGruppo);
    }
}
