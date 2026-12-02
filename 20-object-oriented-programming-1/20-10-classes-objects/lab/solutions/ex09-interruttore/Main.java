// Esercizio 9 · Interruttore e Lampadina
// Obiettivo: due oggetti che contengono il riferimento allo stesso terzo oggetto
public class Main {
    public static void main(String[] args) {
        Lampadina lampadina = new Lampadina(6);
        Interruttore a = new Interruttore(lampadina);
        Interruttore b = new Interruttore(lampadina);

        System.out.println("Stato iniziale: " + lampadina.getStato());
        for (int i = 1; i <= 4; i++) {
            a.premi();
            System.out.println("Premuto A: " + lampadina.getStato());
            b.premi();
            System.out.println("Premuto B: " + lampadina.getStato());
        }
    }
}
