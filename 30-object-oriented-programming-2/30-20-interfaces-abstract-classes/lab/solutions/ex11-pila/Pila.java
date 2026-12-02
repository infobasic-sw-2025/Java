public interface Pila {
    // Mette un elemento in cima; restituisce false se non c'è posto
    boolean push(String elemento);

    // Toglie e restituisce l'elemento in cima; null se la pila è vuota
    String pop();

    boolean vuota();

    int dimensione();
}
