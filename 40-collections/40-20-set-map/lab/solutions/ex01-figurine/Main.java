// Esercizio 1 · Album di figurine
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

public class Main {
    public static void main(String[] args) {
        int[] bustine = { 12, 7, 33, 7, 1, 12, 50, 21, 7, 45 };

        // TreeSet: niente doppioni e numeri in ordine crescente
        Set<Integer> album = new TreeSet<>();
        List<Integer> doppie = new ArrayList<>();
        for (int n : bustine) {
            // add restituisce false se la figurina c'è già
            if (!album.add(n)) {
                doppie.add(n);
            }
        }
        System.out.println("Album: " + album);
        System.out.println("Figurine diverse: " + album.size());
        System.out.println("Doppie: " + doppie);

        System.out.println("C'è la 33? " + album.contains(33));
        System.out.println("C'è la 40? " + album.contains(40));

        // Scambio: si dà una 7 doppia e si riceve la 40
        System.out.println("Scambio: la 40 è nuova? " + album.add(40));
        doppie.remove(Integer.valueOf(7));
        System.out.println("Doppie dopo lo scambio: " + doppie);

        System.out.println("Tolta la 50? " + album.remove(50));
        System.out.println("Tolta la 99? " + album.remove(99));
        System.out.println("Album: " + album);
        System.out.println("Mancano " + (50 - album.size()) + " figurine su 50");

        album.clear();
        System.out.println("Dopo clear: " + album + ", vuoto? " + album.isEmpty());
    }
}
