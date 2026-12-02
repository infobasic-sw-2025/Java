public abstract class Elettrodomestico {
    private String marca;
    private int potenzaWatt;

    // Il costruttore c'è anche se la classe è astratta: lo chiamano le sottoclassi con super(...)
    public Elettrodomestico(String marca, int potenzaWatt) {
        this.marca = marca;
        this.potenzaWatt = potenzaWatt;
    }

    public String getMarca() {
        return marca;
    }

    public int getPotenzaWatt() {
        return potenzaWatt;
    }

    // Consumo in kWh per ogni ora di funzionamento
    public abstract double consumoOrario();

    public double costoGiornaliero(double prezzoKWh) {
        return consumoOrario() * 24 * prezzoKWh;
    }
}
