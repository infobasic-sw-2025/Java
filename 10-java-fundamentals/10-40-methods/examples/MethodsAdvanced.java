public class MethodsAdvanced {

    public static void main(String[] args) {
        System.out.println("Doppio di 7: " + doppio(7));
        System.out.println("Distanza: " + distanza(1, 2, 4, 6));

        stampaRisultato("Somma", somma(10, 20));
        stampaRisultato("Doppio", doppio(15));
    }

    static int somma(int a, int b) {
        return a + b;
    }

    static int doppio(int numero) {
        int risultato = numero * 2;
        return risultato;
    }

    static double distanza(double x1, double y1, double x2, double y2) {
        double dx = x2 - x1;
        double dy = y2 - y1;
        return Math.sqrt(dx * dx + dy * dy);
    }

    static void stampaRisultato(String etichetta, int valore) {
        System.out.println(etichetta + ": " + valore);
    }
}
