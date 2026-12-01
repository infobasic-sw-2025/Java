// Progetto Pizzeria · pizze, topping e drink hanno anche le calorie
public abstract class ProdottoAlimentare implements MenuItem {

    private String nome;
    private int prezzo;
    private int calorie;

    public ProdottoAlimentare(String nome, int prezzo, int calorie) {
        this.nome = nome;
        this.prezzo = prezzo;
        this.calorie = calorie;
    }

    @Override
    public String getNome() {
        return nome;
    }

    @Override
    public int getPrezzo() {
        return prezzo;
    }

    public int getCalorie() {
        return calorie;
    }

    @Override
    public String rigaMenu() {
        return getNome() + " - " + getCalorie() + " kcal - " + Prezzi.euro(getPrezzo());
    }
}
