// Esercizio 10 · Vivaio
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Pianta> piante = new ArrayList<>();
        piante.add(new Pianta("Basilico", 3, 12));
        piante.add(new Pianta("Lavanda", 6, 0));
        piante.add(new Pianta("Rosmarino", 4, 5));
        piante.add(new Pianta("Ortensia", 15, 0));
        piante.add(new Pianta("Limone", 25, 2));
        piante.add(new Pianta("Geranio", 5, 0));

        System.out.println("Piante in vivaio:");
        for (Pianta p : piante) {
            System.out.println("  " + p);
        }

        String[] cercate = { "Rosmarino", "Menta" };
        for (String nome : cercate) {
            Pianta trovata = cerca(piante, nome);
            if (trovata == null) {
                System.out.println(nome + ": non trovata");
            } else {
                System.out.println(nome + ": " + trovata);
            }
        }

        System.out.println("Valore della merce: " + valore(piante) + " EUR");
        System.out.println("Da riordinare: " + esaurite(piante));

        // Una copia per provare il secondo modo di rimuovere
        List<Pianta> copia = new ArrayList<>(piante);

        // Modo 1: Iterator
        int tolte = 0;
        Iterator<Pianta> it = piante.iterator();
        while (it.hasNext()) {
            Pianta p = it.next();
            if (p.getQuantita() == 0) {
                it.remove();
                tolte++;
            }
        }
        System.out.println("Con l'Iterator: tolte " + tolte + ", restano " + piante);

        // Modo 2: for con indice all'indietro, gli indici ancora da visitare non si spostano
        for (int i = copia.size() - 1; i >= 0; i--) {
            if (copia.get(i).getQuantita() == 0) {
                copia.remove(i);
            }
        }
        System.out.println("All'indietro: restano " + copia);
    }

    static Pianta cerca(List<Pianta> piante, String nome) {
        for (Pianta p : piante) {
            if (p.getNome().equalsIgnoreCase(nome)) {
                return p;
            }
        }
        return null;
    }

    static int valore(List<Pianta> piante) {
        int totale = 0;
        for (Pianta p : piante) {
            totale += p.getPrezzo() * p.getQuantita();
        }
        return totale;
    }

    // Filtrare: si crea una lista nuova, l'originale non cambia
    static List<Pianta> esaurite(List<Pianta> piante) {
        List<Pianta> risultato = new ArrayList<>();
        for (Pianta p : piante) {
            if (p.getQuantita() == 0) {
                risultato.add(p);
            }
        }
        return risultato;
    }
}
