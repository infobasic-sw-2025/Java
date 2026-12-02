// Esercizio 4 · Rubrica
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.TreeMap;

public class Main {
    public static void main(String[] args) {
        // LinkedHashMap: le coppie restano nell'ordine di inserimento
        LinkedHashMap<String, String> rubrica = new LinkedHashMap<>();
        rubrica.put("Marco", "340 1112223");
        rubrica.put("Anna", "333 4445556");
        rubrica.put("Luca", "0541 778899");
        rubrica.put("Giulia", "347 9990001");
        System.out.println("Rubrica: " + rubrica);

        // put restituisce il valore che c'era prima, null se la chiave è nuova
        String vecchio = rubrica.put("Marco", "348 5556667");
        System.out.println("Marco aveva " + vecchio + ", ora ha " + rubrica.get("Marco"));
        System.out.println("Numero precedente di Sofia: " + rubrica.put("Sofia", "0541 123456"));

        System.out.println("Anna: " + rubrica.get("Anna"));
        System.out.println("Paolo: " + rubrica.get("Paolo"));
        System.out.println("Paolo: " + rubrica.getOrDefault("Paolo", "non in rubrica"));
        System.out.println("C'è Luca? " + rubrica.containsKey("Luca"));
        System.out.println("Qualcuno ha 333 4445556? " + rubrica.containsValue("333 4445556"));

        // remove restituisce il valore tolto
        System.out.println("Tolto Luca, numero " + rubrica.remove("Luca"));
        System.out.println("Contatti: " + rubrica.size());

        for (Map.Entry<String, String> e : rubrica.entrySet()) {
            System.out.println("  " + e.getKey() + ": " + e.getValue());
        }

        int fissi = 0;
        for (String numero : rubrica.values()) {
            if (numero.startsWith("0")) {
                fissi++;
            }
        }
        System.out.println("Numeri fissi: " + fissi);

        // Metodi di Java 21: firstEntry e lastEntry
        System.out.println("Primo inserito: " + rubrica.firstEntry());
        TreeMap<String, String> alfabetica = new TreeMap<>(rubrica);
        System.out.println("Nomi in ordine: " + alfabetica.keySet());
        System.out.println("Primo in ordine: " + alfabetica.firstEntry().getKey());
        System.out.println("Ultimo in ordine: " + alfabetica.lastEntry().getKey());
    }
}
