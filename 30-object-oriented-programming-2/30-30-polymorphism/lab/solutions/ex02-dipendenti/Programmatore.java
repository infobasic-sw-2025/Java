// Esercizio 2 · Buste paga
public class Programmatore extends Dipendente {
    private static final double PAGA_ORA_EXTRA = 25;
    private int oreStraordinario;

    public Programmatore(String nome, double stipendioBase, int oreStraordinario) {
        super(nome, stipendioBase);
        this.oreStraordinario = oreStraordinario;
    }

    @Override
    public String ruolo() {
        return "Programmatore";
    }

    @Override
    public double calcolaStipendio() {
        return getStipendioBase() + oreStraordinario * PAGA_ORA_EXTRA;
    }
}
