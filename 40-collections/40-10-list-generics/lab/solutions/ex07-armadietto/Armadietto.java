// Esercizio 7 · Armadietto generico
public class Armadietto<T> {
    private int numero;
    private T contenuto; // null quando è vuoto

    public Armadietto(int numero) {
        this.numero = numero;
    }

    public boolean isVuoto() {
        return contenuto == null;
    }

    public boolean deposita(T oggetto) {
        if (!isVuoto()) {
            return false;
        }
        contenuto = oggetto;
        return true;
    }

    // Restituisce il contenuto e svuota l'armadietto
    public T ritira() {
        T oggetto = contenuto;
        contenuto = null;
        return oggetto;
    }

    public int getNumero() {
        return numero;
    }

    @Override
    public String toString() {
        if (isVuoto()) {
            return "Armadietto " + numero + ": vuoto";
        }
        return "Armadietto " + numero + ": " + contenuto;
    }
}
