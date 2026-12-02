// Esercizio 13 · Overloading: la somma
// Obiettivo: tre metodi con lo stesso nome; il compilatore sceglie in base agli argomenti
public class SumOverload {

    static int somma(int a, int b) {
        return a + b;
    }

    static int somma(int a, int b, int c) {
        return a + b + c;
    }

    static double somma(double a, double b) {
        return a + b;
    }

    public static void main(String[] args) {
        System.out.println("somma(3, 5) = " + somma(3, 5));             // due int
        System.out.println("somma(1, 2, 3) = " + somma(1, 2, 3));       // tre int
        System.out.println("somma(1.5, 2.5) = " + somma(1.5, 2.5));     // due double
        // Un int e un double: non c'è somma(int, double), l'int diventa double
        System.out.println("somma(2, 0.5) = " + somma(2, 0.5));
    }
}
