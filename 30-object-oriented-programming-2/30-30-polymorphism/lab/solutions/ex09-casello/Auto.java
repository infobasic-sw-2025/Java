// Esercizio 9 · Casello autostradale
public final class Auto implements Veicolo {
    private String targa;

    public Auto(String targa) {
        this.targa = targa;
    }

    @Override
    public String getTarga() {
        return targa;
    }
}
