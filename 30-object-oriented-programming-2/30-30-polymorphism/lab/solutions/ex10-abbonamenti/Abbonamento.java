// Esercizio 10 · Abbonamenti della palestra: metodo o switch?
public sealed abstract class Abbonamento permits Mensile, Annuale, Ingressi, Giornaliero {
    private String intestatario;

    public Abbonamento(String intestatario) {
        this.intestatario = intestatario;
    }

    public String getIntestatario() {
        return intestatario;
    }

    // Modo 1: ogni sottoclasse calcola il suo prezzo
    public abstract double prezzo();
}
