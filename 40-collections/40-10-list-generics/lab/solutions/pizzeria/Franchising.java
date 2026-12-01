// Progetto Pizzeria · maglietta e tazza: hanno un prezzo, ma niente calorie
public class Franchising implements MenuItem {

    private String nome;
    private int prezzo;

    public Franchising(String nome, int prezzo) {
        this.nome = nome;
        this.prezzo = prezzo;
    }

    @Override
    public String getNome() {
        return nome;
    }

    @Override
    public int getPrezzo() {
        return prezzo;
    }

    @Override
    public String rigaMenu() {
        return nome + " - " + Prezzi.euro(prezzo);
    }

    @Override
    public String sezione() {
        return "Franchising";
    }
}
