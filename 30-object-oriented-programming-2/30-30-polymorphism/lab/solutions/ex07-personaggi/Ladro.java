// Esercizio 7 · Via la catena di instanceof
// Aggiunto dopo: turno() non cambia
public class Ladro extends Personaggio {

    public Ladro(String nome) {
        super(nome);
    }

    @Override
    public String azione() {
        return getNome() + " si nasconde nell'ombra";
    }
}
