public abstract class Veicolo {
    private String targa;
    private int kmPercorsi;

    public Veicolo(String targa, int kmPercorsi) {
        this.targa = targa;
        this.kmPercorsi = kmPercorsi;
    }

    public String getTarga() {
        return targa;
    }

    // Litri di carburante ogni 100 km
    public abstract double consumo();

    public double litriConsumati() {
        return kmPercorsi * consumo() / 100;
    }
}
