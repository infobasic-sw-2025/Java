// Esercizio 6 · Trova l'errore
public class Cane extends Animale {

    public Cane(String nome) {
        super(nome);
    }

    @Override
    public String verso() {
        return "Bau!";
    }

    public void riporta() {
        System.out.println(getNome() + " riporta la pallina");
    }
}
