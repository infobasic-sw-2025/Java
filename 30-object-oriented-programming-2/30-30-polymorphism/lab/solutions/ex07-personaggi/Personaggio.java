// Esercizio 7 · Via la catena di instanceof
public abstract class Personaggio {
    private String nome;

    public Personaggio(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    // Ogni personaggio sa cosa fare nel suo turno: la logica sta nella sottoclasse
    public abstract String azione();
}
