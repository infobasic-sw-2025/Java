public class Ordine implements Loggabile {
    private String codice;
    private double importo;

    public Ordine(String codice, double importo) {
        this.codice = codice;
        this.importo = importo;
    }

    @Override
    public String getInfo() {
        return "Ordine " + codice + ": " + importo + " EUR";
    }
}
