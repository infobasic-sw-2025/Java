// Esercizio 4 · Dado
// Obiettivo: un oggetto che ricorda l'ultimo valore generato
public class Main {
    public static void main(String[] args) {
        Dado dado = new Dado(6);
        System.out.println(dado);

        int sei = 0;
        for (int i = 1; i <= 10; i++) {
            int risultato = dado.lancia();
            System.out.println("Lancio " + i + ": " + risultato);
            if (risultato == 6) {
                sei++;
            }
        }

        System.out.println(dado);
        System.out.println("Numero di 6 usciti su 10 lanci: " + sei);
    }
}
