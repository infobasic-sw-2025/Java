package it.sharedmobility.dominio.veicolo;

import it.sharedmobility.dominio.Posizione;
import it.sharedmobility.dominio.requisito.Requisito;
import it.sharedmobility.dominio.requisito.RequisitoCasco;
import it.sharedmobility.dominio.requisito.RequisitoPatente;
import it.sharedmobility.dominio.utente.CategoriaPatente;

import java.util.List;

public class Scooter extends VeicoloACarburante {

    private static final int TARIFFA_AL_MINUTO = 25;

    public Scooter(int id, String targa, Posizione posizione) {
        super(id, targa, posizione);
    }

    @Override
    public String getTipo() {
        return "Scooter";
    }

    @Override
    public int getTariffaAlMinuto() {
        return TARIFFA_AL_MINUTO;
    }

    @Override
    protected int getMinutiPerPuntoPercentuale() {
        return 6;
    }

    @Override
    public List<Requisito> getRequisiti() {
        return List.of(new RequisitoPatente(CategoriaPatente.A), new RequisitoCasco());
    }
}
