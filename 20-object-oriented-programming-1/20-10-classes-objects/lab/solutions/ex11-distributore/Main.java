// Esercizio 11 · Distributore automatico
// Obiettivo: un array di oggetti con posizioni libere (null) e oggetti che cambiano stato
public class Main {
    public static void main(String[] args) {
        Distributore distributore = new Distributore(5);
        distributore.carica(0, new Prodotto("Acqua", 0.5, 3));
        distributore.carica(1, new Prodotto("Caffè", 0.75, 2));
        distributore.carica(2, new Prodotto("Succo", 1.25, 1));
        distributore.carica(4, new Prodotto("Patatine", 1.5, 4));

        distributore.mostraProdotti();
        System.out.println();

        System.out.println("Resto: " + distributore.acquista(1, 1.0));
        System.out.println("Resto: " + distributore.acquista(2, 2.0));
        System.out.println("Resto: " + distributore.acquista(2, 2.0));
        System.out.println("Resto: " + distributore.acquista(4, 1.0));
        System.out.println("Resto: " + distributore.acquista(3, 1.0));
        System.out.println();

        distributore.mostraProdotti();
    }
}
