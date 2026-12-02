// Esercizio 2 · Rettangolo
// Obiettivo: campi private, getter, setter con validazione e metodi di calcolo
public class Main {
    public static void main(String[] args) {
        Rettangolo r1 = new Rettangolo(4, 6);
        Rettangolo r2 = new Rettangolo(5, 5);
        Rettangolo r3 = new Rettangolo(2.5, 10);

        Rettangolo[] rettangoli = {r1, r2, r3};
        for (Rettangolo r : rettangoli) {
            System.out.println(r);
            System.out.println("  Area: " + r.calcolaArea());
            System.out.println("  Perimetro: " + r.calcolaPerimetro());
            if (r.isQuadrato()) {
                System.out.println("  È un quadrato");
            }
        }

        // Il setter rifiuta i valori non positivi: il campo resta invariato
        r1.setBase(-3);
        System.out.println("Base di r1 dopo setBase(-3): " + r1.getBase());
    }
}
