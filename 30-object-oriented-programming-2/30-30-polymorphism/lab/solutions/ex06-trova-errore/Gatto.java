// Esercizio 6 · Trova l'errore
public class Gatto extends Animale {

    public Gatto(String nome) {
        super(nome);
    }

    // Frammento 5 corretto: stessa firma di Animale, senza parametri
    @Override
    public String verso() {
        return "Miao!";
    }

    public void faiLeFusa() {
        System.out.println(getNome() + " fa le fusa");
    }
}
