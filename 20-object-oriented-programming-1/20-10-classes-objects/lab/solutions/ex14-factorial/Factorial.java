// Esercizio 14 · Il fattoriale ricorsivo
// Obiettivo: la stessa funzione scritta con un ciclo e con la ricorsione
public class Factorial {

    static long fattorialeIterativo(int n) {
        long risultato = 1;
        for (int i = 2; i <= n; i++) {
            risultato *= i;
        }
        return risultato;
    }

    static long fattorialeRicorsivo(int n) {
        if (n <= 1) {
            return 1;                          // caso base
        }
        return n * fattorialeRicorsivo(n - 1); // chiamata ricorsiva
    }

    public static void main(String[] args) {
        int primoNegativo = 0;
        for (int n = 1; n <= 25; n++) {
            long iterativo = fattorialeIterativo(n);
            long ricorsivo = fattorialeRicorsivo(n);
            String confronto = (iterativo == ricorsivo) ? "uguali" : "DIVERSI";
            System.out.println(n + "! = " + iterativo + " | " + ricorsivo + " | " + confronto);
            if (iterativo < 0 && primoNegativo == 0) {
                primoNegativo = n;
            }
        }
        System.out.println("Primo n con risultato negativo: " + primoNegativo);
    }
}
