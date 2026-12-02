// Esercizio 9 · Casello autostradale
public final class Furgone implements Veicolo {
    private String targa;

    public Furgone(String targa) {
        this.targa = targa;
    }

    @Override
    public String getTarga() {
        return targa;
    }
}
