// Esercizio 1 · Leggere lo stack trace
public class Main {

    static int tempoTotale(int[] giri) {
        int totale = 0;
        for (int i = 0; i < giri.length; i++) { // era i <= giri.length
            totale += giri[i];
        }
        return totale;
    }

    static void stampaRiepilogo(String pilota, int[] giri) {
        System.out.println(pilota + ": " + tempoTotale(giri) + " secondi");
    }

    public static void main(String[] args) {
        System.out.println("Gara di kart");
        stampaRiepilogo("Bianchi", new int[] {62, 59, 61});
        System.out.println("Fine della gara");
    }
}
