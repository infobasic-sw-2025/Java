// Esercizio 11 · Parco divertimenti
public class Autoscontro extends Attrazione {
    public static final int ALTEZZA_GUIDA = 130;

    public Autoscontro(String nome, int gettoni) {
        super(nome, gettoni);
    }

    @Override
    public boolean adatta(int altezzaCm) {
        return altezzaCm >= ALTEZZA_GUIDA;
    }

    @Override
    public String descrizione() {
        return "autoscontro, si guida da " + ALTEZZA_GUIDA + " cm";
    }
}
