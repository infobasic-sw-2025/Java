// Esercizio 2 · Temperature della settimana
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        String[] giorni = { "lun", "mar", "mer", "gio", "ven", "sab", "dom" };

        // List<Integer>, non List<int>: add(12) fa l'autoboxing
        List<Integer> temperature = new ArrayList<>();
        temperature.add(12);
        temperature.add(15);
        temperature.add(18);
        temperature.add(21);
        temperature.add(17);
        temperature.add(14);
        temperature.add(15);

        for (int i = 0; i < temperature.size(); i++) {
            System.out.println(giorni[i] + " " + temperature.get(i) + "°");
        }

        int somma = 0;
        int max = temperature.get(0);
        int min = temperature.get(0);
        for (int t : temperature) { // unboxing: Integer -> int
            somma += t;
            if (t > max) {
                max = t;
            }
            if (t < min) {
                min = t;
            }
        }
        double media = (double) somma / temperature.size();
        System.out.println("Media: " + media + "°");
        System.out.println("Più caldo: " + giorni[temperature.indexOf(max)] + " (" + max + "°)");
        System.out.println("Più freddo: " + giorni[temperature.indexOf(min)] + " (" + min + "°)");

        int sopra = 0;
        for (int t : temperature) {
            if (t > media) {
                sopra++;
            }
        }
        System.out.println("Giorni sopra la media: " + sopra);
    }
}
