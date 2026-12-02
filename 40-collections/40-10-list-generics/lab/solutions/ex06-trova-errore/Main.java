// Esercizio 6 · Trova l'errore (versioni corrette dei frammenti)
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // Frammento 1: nei generics vanno le classi, quindi il wrapper Integer
        List<Integer> punti = new ArrayList<>();
        punti.add(10);
        System.out.println(punti);

        // Frammento 2: List è un'interfaccia, si crea un ArrayList
        List<String> citta = new ArrayList<>();
        citta.add("Bari");
        System.out.println(citta);

        // Frammento 3: in una List<String> vanno stringhe
        List<String> colori = new ArrayList<>();
        colori.add("7");
        System.out.println(colori);

        // Frammento 4: gli indici vanno da 0 a size() - 1
        List<String> semaforo = new ArrayList<>(List.of("rosso", "giallo", "verde"));
        for (int i = 0; i < semaforo.size(); i++) {
            System.out.println(semaforo.get(i));
        }

        // Frammento 5: con il tipo dichiarato l'errore lo trova il compilatore
        List<String> lista = new ArrayList<>();
        lista.add("rosso");
        lista.add("3");
        String s = lista.get(1);
        System.out.println(s);

        // Frammento 6: si rimuove con l'Iterator
        List<String> tinte = new ArrayList<>(List.of("rosso", "verde", "blu", "viola"));
        Iterator<String> it = tinte.iterator();
        while (it.hasNext()) {
            if (it.next().startsWith("v")) {
                it.remove();
            }
        }
        System.out.println(tinte);

        // Frammento 7: per togliere il valore 1 serve un Integer
        List<Integer> numeri = new ArrayList<>(List.of(1, 5, 8));
        numeri.remove(Integer.valueOf(1));
        System.out.println(numeri);
    }
}
