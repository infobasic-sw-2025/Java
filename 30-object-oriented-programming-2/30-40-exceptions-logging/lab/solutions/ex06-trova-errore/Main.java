// Esercizio 6 · Trova l'errore (versioni corrette dei frammenti)
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Main {

    // Frammento 6: IllegalArgumentException è unchecked, throws non serve
    static void impostaVelocita(int kmh) {
        if (kmh < 0) {
            throw new IllegalArgumentException("Velocità non valida: " + kmh);
        }
        System.out.println("Velocità: " + kmh + " km/h");
    }

    // Frammento 7: l'eccezione checked va dichiarata con throws
    static void prenota(int posti) throws TavoloPienoException {
        if (posti > 4) {
            throw new TavoloPienoException("Massimo 4 posti, richiesti " + posti);
        }
        System.out.println("Tavolo per " + posti + " prenotato");
    }

    public static void main(String[] args) {
        // Frammento 1: la variabile si dichiara prima del try
        int pezzi = 0;
        try {
            pezzi = Integer.parseInt("12");
        } catch (NumberFormatException e) {
            System.out.println("Non è un numero");
        }
        System.out.println(pezzi);

        // Frammento 2: FileNotFoundException è checked, va gestita
        try (Scanner sc = new Scanner(new File("orari.txt"))) {
            System.out.println(sc.nextLine());
        } catch (FileNotFoundException e) {
            System.out.println("File orari.txt non trovato");
        }

        // Frammento 3: il catch deve essere del tipo giusto
        try {
            int[] voli = new int[3];
            voli[3] = 1;
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Indice fuori dall'array: " + e.getMessage());
        }

        // Frammento 4: nel try nessuna riga può lanciare FileNotFoundException, il try non serve
        int posti = 4;
        System.out.println("Posti: " + posti);

        // Frammento 5: l'eccezione si crea con new
        try {
            String codice = "";
            if (codice.isEmpty()) {
                throw new IllegalArgumentException("Codice vuoto");
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Errore: " + e.getMessage());
        }

        // Frammento 6: funzionava già
        try {
            impostaVelocita(-3);
        } catch (IllegalArgumentException e) {
            System.out.println("Errore: " + e.getMessage());
        }

        // Frammento 7: chi chiama prenota deve gestire l'eccezione
        try {
            prenota(2);
            prenota(6);
        } catch (TavoloPienoException e) {
            System.out.println("Errore: " + e.getMessage());
        }
    }
}
