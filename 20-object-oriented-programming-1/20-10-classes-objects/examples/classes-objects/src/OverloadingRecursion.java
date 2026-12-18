public class OverloadingRecursion {

    public static void main(String[] args) {
        System.out.println(somma(3, 5));
        System.out.println(somma(1.5, 2.5));
        System.out.println(somma(1, 2, 3));
        System.out.println("5! = " + fattoriale(5));
    }

    static int somma(int a, int b) {
        return a + b;
    }

    static double somma(double a, double b) {
        return a + b;
    }

    static int somma(int a, int b, int c) {
        return a + b + c;
    }

    static long fattoriale(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("Il fattoriale non è definito per i negativi: " + n);
        }
        if (n <= 1) {
            return 1;
        }
        return n * fattoriale(n - 1);
    }
}
