import java.util.ArrayList;
import java.util.List;

// Progetto Pizzeria · una margherita più una lista di topping, anche ripetuti
public class Pizza extends ProdottoAlimentare {

    private static final int PREZZO_BASE = 499;
    private static final int CALORIE_BASE = 1104;
    private static final int SUPPLEMENTO_FAMIGLIA = 415;

    private List<Topping> topping = new ArrayList<>();
    private boolean famiglia;

    // nome della combinazione: "Margherita", "Hawaiian"...
    public Pizza(String nome) {
        super(nome, PREZZO_BASE, CALORIE_BASE);
    }

    public Pizza aggiungi(Topping t) {
        topping.add(t);
        return this;
    }

    public Pizza formatoFamiglia() {
        famiglia = true;
        return this;
    }

    @Override
    public String getNome() {
        String nome = super.getNome();
        if (famiglia) {
            nome += " (famiglia)";
        }
        return nome;
    }

    @Override
    public int getPrezzo() {
        int prezzo = super.getPrezzo();
        for (Topping t : topping) {
            prezzo += t.getPrezzo();
        }
        if (famiglia) {
            prezzo += SUPPLEMENTO_FAMIGLIA;
        }
        return prezzo;
    }

    @Override
    public int getCalorie() {
        int calorie = super.getCalorie();
        for (Topping t : topping) {
            calorie += t.getCalorie();
        }
        if (famiglia) {
            calorie = calorie * 2;
        }
        return calorie;
    }

    // gli ingredienti: pomodoro e mozzarella, poi i topping
    public String ingredienti() {
        String testo = "pomodoro, mozzarella";
        for (Topping t : topping) {
            testo += ", " + t.getNome().toLowerCase();
        }
        return testo;
    }

    @Override
    public String rigaMenu() {
        return getNome() + " (" + ingredienti() + ") - " + getCalorie() + " kcal - " + Prezzi.euro(getPrezzo());
    }

    @Override
    public String sezione() {
        return "Pizze";
    }
}
