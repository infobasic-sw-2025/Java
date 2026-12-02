// Esercizio 1 · Scaletta del concerto
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // Si dichiara l'interfaccia List, si crea un ArrayList
        List<String> scaletta = new ArrayList<>();
        scaletta.add("Azzurro");
        scaletta.add("Volare");
        scaletta.add("Albachiara");
        scaletta.add("Vita spericolata");
        System.out.println("Scaletta: " + scaletta);

        scaletta.add(0, "Intro");
        System.out.println("Con l'intro: " + scaletta);

        int posizione = scaletta.indexOf("Volare");
        scaletta.set(posizione, "Il cielo in una stanza");
        System.out.println("Volare era alla posizione " + posizione + ", ora c'è " + scaletta.get(posizione));

        // remove(Object) restituisce true o false, remove(int) l'elemento tolto
        boolean tolta = scaletta.remove("Albachiara");
        System.out.println("Tolta Albachiara? " + tolta);
        String ultima = scaletta.remove(scaletta.size() - 1);
        System.out.println("Tolta l'ultima: " + ultima);

        System.out.println("Brani: " + scaletta.size());
        for (int i = 0; i < scaletta.size(); i++) {
            System.out.println((i + 1) + ". " + scaletta.get(i));
        }
        System.out.println("Contiene Volare? " + scaletta.contains("Volare"));

        scaletta.clear();
        System.out.println("Dopo clear: " + scaletta + ", vuota? " + scaletta.isEmpty());
    }
}
