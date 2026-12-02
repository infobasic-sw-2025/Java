public class Frigorifero extends Elettrodomestico {

    public Frigorifero(String marca, int potenzaWatt) {
        super(marca, potenzaWatt);
    }

    @Override
    public double consumoOrario() {
        // Usa il 30% della potenza
        return getPotenzaWatt() * 0.3 / 1000;
    }
}
