// Esercizio 3 · Biglietti del cinema
public class Biglietto {
    private String film;
    private double prezzoBase;

    public Biglietto(String film, double prezzoBase) {
        this.film = film;
        this.prezzoBase = prezzoBase;
    }

    public String getFilm() {
        return film;
    }

    public double getPrezzoBase() {
        return prezzoBase;
    }

    public String tipo() {
        return "Intero";
    }

    public double prezzo() {
        return prezzoBase;
    }

    // Usa tipo() e prezzo(): a runtime si eseguono le versioni della sottoclasse
    public void stampa() {
        System.out.println(String.format("%-8s %-10s %5.2f EUR", film, tipo(), prezzo()));
    }
}
