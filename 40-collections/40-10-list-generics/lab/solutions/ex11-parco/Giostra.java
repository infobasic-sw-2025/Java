// Esercizio 11 · Parco divertimenti
public class Giostra extends Attrazione {

    public Giostra(String nome, int gettoni) {
        super(nome, gettoni);
    }

    @Override
    public boolean adatta(int altezzaCm) {
        return true;
    }

    @Override
    public String descrizione() {
        return "giostra per tutti";
    }
}
