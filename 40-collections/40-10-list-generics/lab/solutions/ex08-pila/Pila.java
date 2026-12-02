// Esercizio 8 · Pila generica
import java.util.ArrayList;
import java.util.List;

public class Pila<T> {
    // La cima della pila è l'ultimo elemento della lista
    private List<T> elementi = new ArrayList<>();

    public void push(T elemento) {
        elementi.addLast(elemento);
    }

    public T pop() {
        if (elementi.isEmpty()) {
            return null;
        }
        return elementi.removeLast();
    }

    public T cima() {
        if (elementi.isEmpty()) {
            return null;
        }
        return elementi.getLast();
    }

    public boolean isEmpty() {
        return elementi.isEmpty();
    }

    public int size() {
        return elementi.size();
    }

    @Override
    public String toString() {
        return "fondo " + elementi + " cima";
    }
}
