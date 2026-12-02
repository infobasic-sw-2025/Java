public class Lavatrice extends Elettrodomestico {

    public Lavatrice(String marca, int potenzaWatt) {
        super(marca, potenzaWatt);
    }

    @Override
    public double consumoOrario() {
        // Usa il 70% della potenza; i watt diventano kW dividendo per 1000
        return getPotenzaWatt() * 0.7 / 1000;
    }
}
