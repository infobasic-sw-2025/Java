// Esercizio 7 · Posti al cinema
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
        prova("senza equals e hashCode",
                new PostoSenzaMetodi('F', 7), new PostoSenzaMetodi('F', 7),
                new PostoSenzaMetodi('F', 8), new PostoSenzaMetodi('F', 7));
        prova("solo equals",
                new PostoSoloEquals('F', 7), new PostoSoloEquals('F', 7),
                new PostoSoloEquals('F', 8), new PostoSoloEquals('F', 7));
        prova("equals e hashCode",
                new Posto('F', 7), new Posto('F', 7),
                new Posto('F', 8), new Posto('F', 7));

        Posto a = new Posto('F', 7);
        Posto b = new Posto('F', 7);
        System.out.println("hashCode di " + a + ": " + a.hashCode() + " e " + b.hashCode());
    }

    // Riceve Object: HashSet e List chiamano equals e hashCode della classe vera
    static void prova(String titolo, Object primo, Object doppione, Object altro, Object cercato) {
        System.out.println("--- " + titolo + " ---");
        System.out.println("primo.equals(doppione)? " + primo.equals(doppione));
        System.out.println("Stesso hashCode? " + (primo.hashCode() == doppione.hashCode()));

        Set<Object> prenotati = new HashSet<>();
        prenotati.add(primo);
        prenotati.add(doppione);
        prenotati.add(altro);
        System.out.println("Posti nel set: " + prenotati.size());
        System.out.println("Il set contiene " + cercato + "? " + prenotati.contains(cercato));

        List<Object> lista = new ArrayList<>();
        lista.add(primo);
        lista.add(altro);
        System.out.println("La lista contiene " + cercato + "? " + lista.contains(cercato));
    }
}
