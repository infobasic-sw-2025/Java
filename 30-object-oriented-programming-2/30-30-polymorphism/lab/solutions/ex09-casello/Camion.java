// Esercizio 9 · Casello autostradale
public final class Camion implements Veicolo {
    private String targa;
    private int assi;

    public Camion(String targa, int assi) {
        this.targa = targa;
        this.assi = assi;
    }

    @Override
    public String getTarga() {
        return targa;
    }

    public int getAssi() {
        return assi;
    }
}
