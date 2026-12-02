// Esercizio 2 · Quale eccezione?
public class Main {
    static String soprannome; // nessun valore: è null

    public static void main(String[] args) {
        // Caso 1: un metodo chiamato su null
        try {
            System.out.println(soprannome.length());
        } catch (NullPointerException e) {
            System.out.println("Caso 1: " + e);
        }

        // Caso 2: l'array ha gli indici da 0 a 3
        try {
            int[] posti = new int[4];
            posti[4] = 1;
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Caso 2: " + e);
        }

        // Caso 3: divisione intera per zero
        try {
            int fette = 8;
            int persone = 0;
            System.out.println(fette / persone);
        } catch (ArithmeticException e) {
            System.out.println("Caso 3: " + e);
        }

        // Caso 4: "12.5" non è un intero
        try {
            int quantita = Integer.parseInt("12.5");
            System.out.println(quantita);
        } catch (NumberFormatException e) {
            System.out.println("Caso 4: " + e);
            System.out.println("  messaggio: " + e.getMessage());
            System.out.println("  classe: " + e.getClass().getName());
        }

        // Caso 5: l'oggetto è una String, non un Integer
        try {
            Object valore = "42";
            Integer numero = (Integer) valore;
            System.out.println(numero);
        } catch (ClassCastException e) {
            System.out.println("Caso 5: " + e);
        }

        // Caso 6: repeat non accetta un numero negativo
        try {
            System.out.println("ab".repeat(-2));
        } catch (IllegalArgumentException e) {
            System.out.println("Caso 6: " + e);
        }
    }
}
