// Esercizio 11 · Parco divertimenti
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // Una lista della superclasse contiene oggetti di tutte le sottoclassi
        List<Attrazione> parco = new ArrayList<>();
        parco.add(new Giostra("Cavalli", 2));
        parco.add(new Ottovolante("Drago", 5, 140));
        parco.add(new Autoscontro("Scontri", 3));
        parco.add(new Ottovolante("Bruco", 3, 100));
        parco.add(new Giostra("Tazze", 2));
        parco.add(new Ottovolante("Tornado", 6, 150));

        System.out.println("Parco:");
        for (Attrazione a : parco) {
            System.out.println(String.format("  %-8s %d gettoni  %s", a.getNome(), a.getGettoni(), a.descrizione()));
        }

        int[] altezze = { 110, 145 };
        for (int h : altezze) {
            List<Attrazione> giro = adatte(parco, h);
            System.out.println("Per " + h + " cm: " + giro + ", " + gettoniTotali(giro) + " gettoni");
        }

        List<Ottovolante> ottovolanti = soloOttovolanti(parco);
        System.out.println("Ottovolanti: " + ottovolanti);
        Ottovolante difficile = ottovolanti.getFirst();
        for (Ottovolante o : ottovolanti) {
            if (o.getAltezzaMinima() > difficile.getAltezzaMinima()) {
                difficile = o;
            }
        }
        System.out.println("Il più impegnativo: " + difficile + " (" + difficile.getAltezzaMinima() + " cm)");
    }

    // adatta() è polimorfico: ogni attrazione applica la sua regola
    static List<Attrazione> adatte(List<Attrazione> parco, int altezzaCm) {
        List<Attrazione> risultato = new ArrayList<>();
        for (Attrazione a : parco) {
            if (a.adatta(altezzaCm)) {
                risultato.add(a);
            }
        }
        return risultato;
    }

    static int gettoniTotali(List<Attrazione> giro) {
        int totale = 0;
        for (Attrazione a : giro) {
            totale += a.getGettoni();
        }
        return totale;
    }

    // Pattern matching: solo gli ottovolanti finiscono nella lista
    static List<Ottovolante> soloOttovolanti(List<Attrazione> parco) {
        List<Ottovolante> risultato = new ArrayList<>();
        for (Attrazione a : parco) {
            if (a instanceof Ottovolante o) {
                risultato.add(o);
            }
        }
        return risultato;
    }
}
