// Esercizio 7 · Via la catena di instanceof
public class Guerriero extends Personaggio {
    private int forza;

    public Guerriero(String nome, int forza) {
        super(nome);
        this.forza = forza;
    }

    @Override
    public String azione() {
        return getNome() + " colpisce con la spada: " + forza + " danni";
    }
}
