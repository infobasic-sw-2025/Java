// Esercizio 10 · Abbonamenti della palestra: metodo o switch?
public final class Annuale extends Abbonamento {

    public Annuale(String intestatario) {
        super(intestatario);
    }

    @Override
    public double prezzo() {
        return 400;
    }
}
