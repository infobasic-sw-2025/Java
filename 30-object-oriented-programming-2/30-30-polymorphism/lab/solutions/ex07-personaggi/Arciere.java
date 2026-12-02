// Esercizio 7 · Via la catena di instanceof
public class Arciere extends Personaggio {
    private int frecce;

    public Arciere(String nome, int frecce) {
        super(nome);
        this.frecce = frecce;
    }

    @Override
    public String azione() {
        return getNome() + " scocca " + frecce + " frecce: " + (frecce * 4) + " danni";
    }
}
