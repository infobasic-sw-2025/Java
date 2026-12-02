// Esercizio 8 · Spedizioni: switch sui tipi
public class Internazionale extends Spedizione {
    private String paese;

    public Internazionale(String codice, double pesoKg, String paese) {
        super(codice, pesoKg);
        this.paese = paese;
    }

    public String getPaese() {
        return paese;
    }
}
