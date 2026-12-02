// Esercizio 2 · Buste paga
public class Manager extends Dipendente {
    private static final double BONUS = 500;

    public Manager(String nome, double stipendioBase) {
        super(nome, stipendioBase);
    }

    @Override
    public String ruolo() {
        return "Manager";
    }

    @Override
    public double calcolaStipendio() {
        return getStipendioBase() + BONUS;
    }
}
