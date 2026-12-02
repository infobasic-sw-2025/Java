// Esercizio 9 · Casello autostradale
public final class Moto implements Veicolo {
    private String targa;

    public Moto(String targa) {
        this.targa = targa;
    }

    @Override
    public String getTarga() {
        return targa;
    }
}
