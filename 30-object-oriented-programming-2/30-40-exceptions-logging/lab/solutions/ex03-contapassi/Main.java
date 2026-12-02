// Esercizio 3 · Il contapassi
import java.util.Scanner;

public class Main {

    // Chiede l'obiettivo finché l'utente scrive un numero intero
    static int leggiObiettivo(Scanner sc) {
        while (true) {
            System.out.print("Obiettivo di passi al giorno: ");
            String testo = sc.nextLine();
            try {
                return Integer.parseInt(testo);
            } catch (NumberFormatException e) {
                System.out.println("Non è un numero intero, riprova.");
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int obiettivo = leggiObiettivo(sc);

        String[] giorni = {"Lunedì", "Martedì", "Mercoledì", "Giovedì", "Venerdì", "Sabato", "Domenica"};
        String[] letture = {"8500", "12000", "n/d", "10400", "", "7.300", "6100"};

        int validi = 0;
        int totale = 0;
        int raggiunti = 0;
        for (int i = 0; i < letture.length; i++) {
            try {
                int passi = Integer.parseInt(letture[i]);
                validi++;
                totale += passi;
                if (passi >= obiettivo) {
                    raggiunti++;
                    System.out.println(giorni[i] + ": " + passi + " passi (obiettivo raggiunto)");
                } else {
                    System.out.println(giorni[i] + ": " + passi + " passi");
                }
            } catch (NumberFormatException e) {
                // il catch non è vuoto: si scrive quale lettura è stata scartata
                System.out.println(giorni[i] + ": lettura non valida (" + e.getMessage() + ")");
            }
        }

        System.out.println("Giorni validi: " + validi + ", passi totali: " + totale + ", media: " + (totale / validi));
        System.out.println("Obiettivo raggiunto in " + raggiunti + " giorni su " + validi);
    }
}
