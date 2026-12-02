// Esercizio 10 · Abbonamenti della palestra: metodo o switch?
public final class Ingressi extends Abbonamento {
    private int numero;

    public Ingressi(String intestatario, int numero) {
        super(intestatario);
        this.numero = numero;
    }

    public int getNumero() {
        return numero;
    }

    @Override
    public double prezzo() {
        return numero * 8;
    }
}
