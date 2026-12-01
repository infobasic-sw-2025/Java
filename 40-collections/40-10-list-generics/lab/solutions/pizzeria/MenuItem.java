// Progetto Pizzeria · tutto quello che compare sul menù
public interface MenuItem {

    String getNome();

    int getPrezzo();        // in centesimi: 499 = 4,99 euro

    String rigaMenu();      // la riga stampata sul menù

    String sezione();       // la sezione del menù: "Pizze", "Drink"...
}
