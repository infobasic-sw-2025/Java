// Esercizio 5 · Conta le parole
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public class Main {
    public static void main(String[] args) {
        String testo = "Il gatto dorme sul divano e il cane dorme sotto il tavolo e il gatto sogna il cane";
        String[] parole = testo.toLowerCase().split(" ");

        // Contatore: se la parola non c'è, getOrDefault restituisce 0
        Map<String, Integer> conteggio = new TreeMap<>();
        Map<String, Integer> perComparsa = new LinkedHashMap<>();
        for (String p : parole) {
            conteggio.put(p, conteggio.getOrDefault(p, 0) + 1);
            perComparsa.put(p, perComparsa.getOrDefault(p, 0) + 1);
        }
        System.out.println("Parole: " + parole.length + ", diverse: " + conteggio.size());
        for (Map.Entry<String, Integer> e : conteggio.entrySet()) {
            System.out.println("  " + e.getKey() + ": " + e.getValue());
        }
        System.out.println("In ordine di comparsa: " + perComparsa);

        // La più frequente: a parità resta la prima trovata
        String top = null;
        int max = 0;
        List<String> unaVolta = new ArrayList<>();
        for (Map.Entry<String, Integer> e : conteggio.entrySet()) {
            if (e.getValue() > max) {
                max = e.getValue();
                top = e.getKey();
            }
            if (e.getValue() == 1) {
                unaVolta.add(e.getKey());
            }
        }
        System.out.println("Più frequente: " + top + " (" + max + " volte)");
        System.out.println("Una volta sola: " + unaVolta);

        // Le chiavi possono essere anche numeri
        Map<Integer, Integer> perLunghezza = new TreeMap<>();
        for (String p : parole) {
            int lun = p.length();
            perLunghezza.put(lun, perLunghezza.getOrDefault(lun, 0) + 1);
        }
        System.out.println("Parole per lunghezza: " + perLunghezza);
    }
}
