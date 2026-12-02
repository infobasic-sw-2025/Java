// Esercizio 8 · Spedizioni: switch sui tipi
public abstract class Spedizione {
    private String codice;
    private double pesoKg;

    public Spedizione(String codice, double pesoKg) {
        this.codice = codice;
        this.pesoKg = pesoKg;
    }

    public String getCodice() {
        return codice;
    }

    public double getPesoKg() {
        return pesoKg;
    }
}
