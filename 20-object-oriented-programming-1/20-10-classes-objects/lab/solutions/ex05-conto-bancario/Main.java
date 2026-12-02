// Esercizio 5 · Conto bancario
// Obiettivo: proteggere lo stato con private e metodi che validano le operazioni
public class Main {
    public static void main(String[] args) {
        ContoBancario c1 = new ContoBancario("Anna Rossi", "IT001");
        ContoBancario c2 = new ContoBancario("Marco Bianchi", "IT002");

        c1.versa(1000);
        c1.versa(-50);
        System.out.println("Prelievo di 300 da c1: " + c1.preleva(300));
        System.out.println("Prelievo di 900 da c1: " + c1.preleva(900));

        c2.versa(250);
        System.out.println("Prelievo di 100 da c2: " + c2.preleva(100));
        System.out.println("Prelievo di -20 da c2: " + c2.preleva(-20));

        System.out.println();
        System.out.println(c1);
        System.out.println(c2);
    }
}
