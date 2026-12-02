// Esercizio 4 · Tombola
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        int[] uscite = { 27, 3, 90, 1, 45, 3, 12 };
        List<Integer> estratti = new ArrayList<>();
        for (int n : uscite) {
            estratti.add(n);
        }
        System.out.println("Estratti: " + estratti);

        // remove(1): 1 è un int, quindi è l'indice
        List<Integer> prova1 = new ArrayList<>(estratti);
        prova1.remove(1);
        System.out.println("remove(1): " + prova1);

        // remove(Integer.valueOf(1)): è un oggetto, quindi il valore
        List<Integer> prova2 = new ArrayList<>(estratti);
        prova2.remove(Integer.valueOf(1));
        System.out.println("remove(Integer.valueOf(1)): " + prova2);

        List<Integer> unici = new ArrayList<>();
        for (int n : estratti) {
            if (!unici.contains(n)) {
                unici.add(n);
            }
        }
        System.out.println("Senza doppioni: " + unici);

        Collections.sort(unici);
        System.out.println("In ordine: " + unici);
        Collections.reverse(unici);
        System.out.println("Dal più alto: " + unici);

        System.out.println("È uscito il 90? " + unici.contains(90));
        int somma = 0;
        for (int n : unici) {
            somma += n;
        }
        System.out.println("Somma: " + somma);
    }
}
