// Esercizio 9 · Metodi generici
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Integer> dadi = List.of(3, 6, 2, 6, 1, 6, 3);
        stampaNumerata(dadi);
        System.out.println("Il 6 è uscito " + conta(dadi, 6) + " volte");
        System.out.println("Senza doppioni: " + senzaDoppioni(dadi));
        System.out.println("Più frequente: " + piuFrequente(dadi));
        System.out.println("---");

        List<String> risposte = List.of("sì", "no", "sì", "forse", "sì", "no");
        stampaNumerata(risposte);
        System.out.println("\"no\" compare " + conta(risposte, "no") + " volte");
        System.out.println("Senza doppioni: " + senzaDoppioni(risposte));
        System.out.println("Più frequente: " + piuFrequente(risposte));
    }

    // <T> prima del tipo di ritorno: T è il tipo degli elementi, lo deduce il compilatore
    static <T> void stampaNumerata(List<T> lista) {
        for (int i = 0; i < lista.size(); i++) {
            System.out.println((i + 1) + ". " + lista.get(i));
        }
    }

    static <T> int conta(List<T> lista, T cercato) {
        int volte = 0;
        for (T elemento : lista) {
            if (elemento.equals(cercato)) {
                volte++;
            }
        }
        return volte;
    }

    static <T> List<T> senzaDoppioni(List<T> lista) {
        List<T> risultato = new ArrayList<>();
        for (T elemento : lista) {
            if (!risultato.contains(elemento)) {
                risultato.add(elemento);
            }
        }
        return risultato;
    }

    // A parità di volte vince il primo che compare
    static <T> T piuFrequente(List<T> lista) {
        T migliore = null;
        int massimo = 0;
        for (T elemento : lista) {
            int volte = conta(lista, elemento);
            if (volte > massimo) {
                massimo = volte;
                migliore = elemento;
            }
        }
        return migliore;
    }
}
