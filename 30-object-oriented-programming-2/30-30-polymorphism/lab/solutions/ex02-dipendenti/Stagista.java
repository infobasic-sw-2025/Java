// Esercizio 2 · Buste paga
public class Stagista extends Dipendente {

    public Stagista(String nome, double stipendioBase) {
        super(nome, stipendioBase);
    }

    @Override
    public String ruolo() {
        return "Stagista";
    }

    @Override
    public double calcolaStipendio() {
        // Nessun extra
        return getStipendioBase();
    }
}
