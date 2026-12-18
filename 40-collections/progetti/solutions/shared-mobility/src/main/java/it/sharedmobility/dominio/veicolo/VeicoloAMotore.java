package it.sharedmobility.dominio.veicolo;

import it.sharedmobility.dominio.Posizione;

public abstract class VeicoloAMotore extends Veicolo implements Alimentato {

    public static final int LIVELLO_MINIMO_PER_NOLEGGIO = 15;
    private static final int LIVELLO_PIENO = 100;

    private int livelloEnergia = LIVELLO_PIENO;

    protected VeicoloAMotore(int id, Posizione posizione) {
        super(id, posizione);
    }

    protected abstract int getMinutiPerPuntoPercentuale();

    @Override
    public int getLivelloEnergia() {
        return livelloEnergia;
    }

    @Override
    public void rifornisci() {
        if (isNoleggiato()) {
            throw new IllegalStateException("Non si rifornisce un veicolo noleggiato");
        }
        livelloEnergia = LIVELLO_PIENO;
    }

    @Override
    protected boolean isPronto() {
        return livelloEnergia >= LIVELLO_MINIMO_PER_NOLEGGIO;
    }

    @Override
    protected void registraUtilizzo(int minuti) {
        livelloEnergia = Math.max(0, livelloEnergia - minuti / getMinutiPerPuntoPercentuale());
    }
}
