package it.sharedmobility.dominio.veicolo;

import it.sharedmobility.dominio.Posizione;
import it.sharedmobility.dominio.requisito.Requisito;

import java.util.List;

public class MonopattinoElettrico extends VeicoloElettrico {

    private static final int TARIFFA_AL_MINUTO = 19;

    public MonopattinoElettrico(int id, Posizione posizione) {
        super(id, posizione);
    }

    @Override
    public String getTipo() {
        return "Monopattino elettrico";
    }

    @Override
    public int getTariffaAlMinuto() {
        return TARIFFA_AL_MINUTO;
    }

    @Override
    protected int getMinutiPerPuntoPercentuale() {
        return 2;
    }

    @Override
    public List<Requisito> getRequisiti() {
        return List.of();
    }
}
