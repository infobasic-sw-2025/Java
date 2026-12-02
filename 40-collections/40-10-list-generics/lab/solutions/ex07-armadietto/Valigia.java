// Esercizio 7 · Armadietto generico
public class Valigia {
    private String colore;
    private int kg;

    public Valigia(String colore, int kg) {
        this.colore = colore;
        this.kg = kg;
    }

    public int getKg() {
        return kg;
    }

    @Override
    public String toString() {
        return "valigia " + colore + " da " + kg + " kg";
    }
}
