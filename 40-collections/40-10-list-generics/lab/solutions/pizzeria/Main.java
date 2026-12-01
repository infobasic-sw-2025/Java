// Progetto Pizzeria · il menù e un ordine
public class Main {

    public static void main(String[] args) {
        Topping mozzarella = new Topping("Mozzarella", 69, 92);
        Topping prosciutto = new Topping("Prosciutto", 99, 35);
        Topping cipolla = new Topping("Cipolla", 69, 22);
        Topping ananas = new Topping("Ananas", 79, 24);
        Topping salame = new Topping("Salame", 99, 86);

        Menu menu = new Menu();
        menu.aggiungi(new Drink("Acqua 0,5 l", 129, 0));
        menu.aggiungi(new Pizza("Margherita"));
        menu.aggiungi(new Pizza("Hawaiian").aggiungi(prosciutto).aggiungi(ananas));
        menu.aggiungi(new Pizza("Salame").aggiungi(salame));
        menu.aggiungi(mozzarella);
        menu.aggiungi(prosciutto);
        menu.aggiungi(cipolla);
        menu.aggiungi(ananas);
        menu.aggiungi(salame);
        menu.aggiungi(new Drink("Limonata 0,33 l", 129, 128));
        menu.aggiungi(new Drink("Vino 0,75 l", 749, 607));
        menu.aggiungi(new Franchising("Maglietta", 2199));
        menu.aggiungi(new Franchising("Tazza", 499));
        menu.stampa();

        System.out.println("== Sotto le 100 kcal ==");
        for (ProdottoAlimentare p : menu.sottoLeCalorie(100)) {
            System.out.println(p.getNome() + " - " + p.getCalorie() + " kcal");
        }
        System.out.println();

        Ordine ordine = new Ordine(4);
        ordine.aggiungi(new Pizza("Margherita").aggiungi(prosciutto).aggiungi(prosciutto));
        ordine.aggiungi(new Drink("Acqua 0,5 l", 129, 0));
        ordine.aggiungi(new Drink("Acqua 0,5 l", 129, 0));
        ordine.aggiungi(new Franchising("Tazza", 499));
        ordine.stampa();

        System.out.println();
        System.out.println("Tolta la tazza? " + ordine.togli("Tazza"));
        System.out.println("Tolto il vino? " + ordine.togli("Vino 0,75 l"));
        ordine.stampa();

        // bonus: formato famiglia
        System.out.println();
        System.out.println(new Pizza("Salame").aggiungi(salame).formatoFamiglia().rigaMenu());

        // bonus: cerca
        System.out.println();
        System.out.println("== Cerca \"sala\" ==");
        for (MenuItem voce : menu.cerca("sala")) {
            System.out.println(voce.rigaMenu());
        }
    }
}
