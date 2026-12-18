package it.sharedmobility.dominio.veicolo;

import it.sharedmobility.dominio.Posizione;

public abstract class VeicoloElettrico extends VeicoloAMotore {

    protected VeicoloElettrico(int id, Posizione posizione) {
        super(id, posizione);
    }

    @Override
    public String getTipoEnergia() {
        return "batteria";
    }
}
