// Esercizio 5 · Linea dell'autobus
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // List.of crea una lista che non si può modificare
        List<String> fermate = List.of("Stazione", "Duomo", "Ospedale", "Università");
        System.out.println("Fermate: " + fermate);
        // fermate.add("Stadio"); // UnsupportedOperationException

        // Copia modificabile
        List<String> linea = new ArrayList<>(fermate);
        linea.addFirst("Deposito");
        linea.addLast("Stadio");
        System.out.println("Linea: " + linea);
        System.out.println("Capolinea: " + linea.getFirst() + " e " + linea.getLast());

        stampaPercorso("Andata: ", linea);
        stampaPercorso("Ritorno:", linea.reversed());
        System.out.println("Linea dopo reversed(): " + linea);

        linea.removeFirst();
        System.out.println("Senza il deposito: " + linea);
        String tolta = linea.removeLast();
        System.out.println("Tolta l'ultima: " + tolta);
        System.out.println("Linea serale: " + linea);
        System.out.println("Fermate di List.of: " + fermate);
    }

    static void stampaPercorso(String titolo, List<String> percorso) {
        String riga = titolo;
        for (int i = 0; i < percorso.size(); i++) {
            if (i > 0) {
                riga += " >";
            }
            riga += " " + percorso.get(i);
        }
        System.out.println(riga);
    }
}
