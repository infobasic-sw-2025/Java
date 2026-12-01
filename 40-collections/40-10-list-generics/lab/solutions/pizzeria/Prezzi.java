// Progetto Pizzeria · i prezzi sono in centesimi, interi: niente errori di arrotondamento
public class Prezzi {

    public static String euro(int centesimi) {
        int cent = centesimi % 100;
        return centesimi / 100 + "," + (cent < 10 ? "0" : "") + cent + " €";
    }
}
