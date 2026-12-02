// Esercizio 3 · Biglietti del cinema
public class BigliettoRidotto extends Biglietto {

    public BigliettoRidotto(String film, double prezzoBase) {
        super(film, prezzoBase);
    }

    @Override
    public String tipo() {
        return "Ridotto";
    }

    // Con @Override il compilatore controlla che la firma sia quella di Biglietto
    @Override
    public double prezzo() {
        return getPrezzoBase() * 0.7;
    }
}
