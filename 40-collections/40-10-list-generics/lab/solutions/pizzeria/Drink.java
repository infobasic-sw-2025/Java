// Progetto Pizzeria
public class Drink extends ProdottoAlimentare {

    public Drink(String nome, int prezzo, int calorie) {
        super(nome, prezzo, calorie);
    }

    @Override
    public String sezione() {
        return "Drink";
    }
}
