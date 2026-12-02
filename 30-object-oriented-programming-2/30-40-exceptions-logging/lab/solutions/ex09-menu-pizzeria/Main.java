// Esercizio 9 · Il menu della pizzeria
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Main {

    // Stampa il menu e restituisce quante pizze ha letto.
    // FileNotFoundException non si gestisce qui: la si dichiara e se ne occupa chi chiama.
    static int stampaMenu(String percorso) throws FileNotFoundException {
        try (Scanner sc = new Scanner(new File(percorso))) {
            int riga = 0;
            int pizze = 0;
            while (sc.hasNextLine()) {
                riga++;
                String[] parti = sc.nextLine().split(";");
                try {
                    int prezzo = Integer.parseInt(parti[1]);
                    pizze++;
                    System.out.println(String.format("%-18s %2d EUR", parti[0], prezzo));
                } catch (NumberFormatException e) {
                    System.out.println("Riga " + riga + " scartata: " + e.getMessage());
                }
            }
            return pizze; // lo Scanner si chiude da solo, anche qui
        }
    }

    public static void main(String[] args) {
        try {
            int pizze = stampaMenu("menu.txt");
            System.out.println("Pizze nel menu: " + pizze);
            stampaMenu("bevande.txt");
            System.out.println("Non eseguita");
        } catch (FileNotFoundException e) {
            System.out.println("File non trovato: " + e.getMessage());
        }
    }
}
