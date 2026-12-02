// Esercizio 11 · Parco divertimenti
public class Ottovolante extends Attrazione {
    private int altezzaMinima;

    public Ottovolante(String nome, int gettoni, int altezzaMinima) {
        super(nome, gettoni);
        this.altezzaMinima = altezzaMinima;
    }

    public int getAltezzaMinima() {
        return altezzaMinima;
    }

    @Override
    public boolean adatta(int altezzaCm) {
        return altezzaCm >= altezzaMinima;
    }

    @Override
    public String descrizione() {
        return "ottovolante, da " + altezzaMinima + " cm";
    }
}
