package it.sharedmobility.dominio.requisito;

import it.sharedmobility.dominio.utente.Utente;

public class RequisitoCasco implements Requisito {

    @Override
    public boolean isSoddisfattoDa(Utente utente) {
        return utente.haCasco();
    }

    @Override
    public String getDescrizione() {
        return "casco";
    }
}
