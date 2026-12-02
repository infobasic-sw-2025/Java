import model.Studente;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

public class App {

    public static void main(String[] args) {

        // ===== Set (HashSet) =====
        System.out.println("***** HashSet *****");

        Set<Studente> studenti = new HashSet<>();
        Studente s1 = new Studente("M001", "Nome 1", "SW");
        Studente s2 = new Studente("M002", "Nome 1", "SW"); // stesso nome, matricola diversa
        Studente s3 = new Studente("M003", "Nome 3", "SW");

        System.out.println(studenti.add(s1)); // true
        System.out.println(studenti.add(s2)); // true: equals confronta solo la matricola
        System.out.println(studenti.size());  // 2
        System.out.println(studenti);         // usa il toString() di Studente; l'ordine non è garantito

        // un altro oggetto con la stessa matricola di s1 è un duplicato
        System.out.println(studenti.add(new Studente("M001", "Altro nome", "SW"))); // false

        for (Studente s : studenti) {
            System.out.println(s);
        }

        System.out.println(studenti.add(s3)); // true

        // ===== Togliere elementi da un Set: l'Iterator =====
        // un remove dentro il for-each lancia una ConcurrentModificationException
        Iterator<Studente> iteratore = studenti.iterator();
        while (iteratore.hasNext()) {
            Studente s = iteratore.next();
            // s.setClasse("Iteratore"); --> che succede? :)
            if (s.getMatricola().equals("M002")) {
                iteratore.remove();
            }
        }
        System.out.println(studenti.size()); // 2

        // ===== Map (HashMap): matricola -> studente =====
        System.out.println("***** HashMap *****");

        Map<String, Studente> mappaStudenti = new HashMap<>();
        mappaStudenti.put(s1.getMatricola(), s1);
        mappaStudenti.put(s2.getMatricola(), s2);
        mappaStudenti.put(s3.getMatricola(), s3);
        System.out.println(mappaStudenti);

        // la mappa e il Set contengono gli stessi oggetti: cambiarne uno si vede da tutte e due
        for (Map.Entry<String, Studente> e : mappaStudenti.entrySet()) {
            e.getValue().setClasse("3SW");
            System.out.println(e.getKey() + " - " + e.getValue());
        }
        System.out.println(studenti);

        // ===== Togliere coppie da una Map: l'Iterator di entrySet() =====
        // una Map non ha iterator(): si scorre una delle sue viste, entrySet(), keySet() o values()
        Iterator<Map.Entry<String, Studente>> iteratoreCoppie = mappaStudenti.entrySet().iterator();
        while (iteratoreCoppie.hasNext()) {
            Map.Entry<String, Studente> e = iteratoreCoppie.next();
            if (e.getValue().getNome().equals("Nome 1")) {
                iteratoreCoppie.remove(); // toglie la coppia dalla mappa
            }
        }
        System.out.println(mappaStudenti); // resta solo M003

        // con keySet() si scorrono solo le chiavi; remove() toglie la coppia intera
        Iterator<String> iteratoreChiavi = mappaStudenti.keySet().iterator();
        while (iteratoreChiavi.hasNext()) {
            if (iteratoreChiavi.next().equals("M003")) {
                iteratoreChiavi.remove();
            }
        }
        System.out.println(mappaStudenti.isEmpty()); // true

        // ===== Attenzione: non cambiare i campi usati da equals e hashCode =====
        // s1 è nel Set con l'hashCode di "M001"; dopo il cambio il Set lo cerca nel posto sbagliato
        s1.setMatricola("M999");
        System.out.println(studenti.contains(s1)); // false, anche se s1 è ancora lì dentro
        System.out.println(studenti.remove(s1));   // false: non si riesce più a toglierlo
        System.out.println(studenti);
    }
}
