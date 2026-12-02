// Esercizio 7 · Via la catena di instanceof
public class Mago extends Personaggio {
    private int mana;

    public Mago(String nome, int mana) {
        super(nome);
        this.mana = mana;
    }

    @Override
    public String azione() {
        return getNome() + " lancia una palla di fuoco: " + (mana / 2) + " danni";
    }
}
