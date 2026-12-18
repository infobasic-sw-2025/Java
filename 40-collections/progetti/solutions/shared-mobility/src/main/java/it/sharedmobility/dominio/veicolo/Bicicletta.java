package it.sharedmobility.dominio.veicolo;

import it.sharedmobility.dominio.Posizione;
import it.sharedmobility.dominio.requisito.Requisito;
import it.sharedmobility.dominio.requisito.RequisitoCasco;

import java.util.List;

public class Bicicletta extends Veicolo {

    private static final int TARIFFA_AL_MINUTO = 9;

    public Bicicletta(int id, Posizione posizione) {
        super(id, posizione);
    }

    @Override
    public String getTipo() {
        return "Bicicletta";
    }

    @Override
    public int getTariffaAlMinuto() {
        return TARIFFA_AL_MINUTO;
    }

    @Override
    public List<Requisito> getRequisiti() {
        return List.of(new RequisitoCasco());
    }
}
