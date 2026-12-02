// Esercizio 10 · Abbonamenti della palestra: metodo o switch?
public final class Mensile extends Abbonamento {

    public Mensile(String intestatario) {
        super(intestatario);
    }

    @Override
    public double prezzo() {
        return 45;
    }
}
