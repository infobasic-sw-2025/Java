// Progetto Pizzeria · un condimento da aggiungere alla pizza
public class Topping extends ProdottoAlimentare {

    public Topping(String nome, int prezzo, int calorie) {
        super(nome, prezzo, calorie);
    }

    @Override
    public String sezione() {
        return "Topping";
    }
}
