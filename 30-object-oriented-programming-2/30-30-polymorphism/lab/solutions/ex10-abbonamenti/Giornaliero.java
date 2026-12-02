// Esercizio 10 · Abbonamenti della palestra: metodo o switch?
// Aggiunto dopo: va in permits, ha il suo prezzo() e un case nello switch
public final class Giornaliero extends Abbonamento {

    public Giornaliero(String intestatario) {
        super(intestatario);
    }

    @Override
    public double prezzo() {
        return 10;
    }
}
