// Esercizio 3 · Biglietti del cinema
public class BigliettoStudente extends Biglietto {

    public BigliettoStudente(String film, double prezzoBase) {
        super(film, prezzoBase);
    }

    @Override
    public String tipo() {
        return "Studente";
    }

    @Override
    public double prezzo() {
        return getPrezzoBase() - 2;
    }
}
