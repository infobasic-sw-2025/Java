public class Main {
    public static void main(String[] args) {
        // Elettrodomestico e = new Elettrodomestico("Boh", 100); // non compila: è astratta

        Elettrodomestico[] casa = { new Lavatrice("Bosch", 2500), new Frigorifero("Smeg", 200) };
        double prezzoKWh = 0.25;
        for (Elettrodomestico e : casa) {
            System.out.println(e.getMarca() + ": " + e.consumoOrario() + " kWh/h, "
                    + e.costoGiornaliero(prezzoKWh) + " EUR al giorno");
        }
    }
}
