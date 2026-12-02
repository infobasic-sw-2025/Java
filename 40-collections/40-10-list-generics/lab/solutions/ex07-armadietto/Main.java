// Esercizio 7 · Armadietto generico
public class Main {
    public static void main(String[] args) {
        Armadietto<String> a12 = new Armadietto<>(12);
        System.out.println(a12);
        a12.deposita("giacca");
        System.out.println(a12);
        if (!a12.deposita("casco")) {
            System.out.println("Armadietto " + a12.getNumero() + " occupato: casco non depositato");
        }
        // ritira() restituisce già una String: niente cast
        String preso = a12.ritira();
        System.out.println("Ritirato: " + preso + " (" + preso.length() + " lettere)");
        System.out.println(a12);
        System.out.println("---");

        Armadietto<Valigia> a7 = new Armadietto<>(7);
        a7.deposita(new Valigia("blu", 18));
        System.out.println(a7);
        // a12.deposita(new Valigia("rossa", 10)); // non compila
        Valigia v = a7.ritira();
        System.out.println("Ritirata: " + v + ", peso " + v.getKg());
        System.out.println(a7);
    }
}
