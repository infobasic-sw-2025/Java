package it.sharedmobility.dominio.requisito;

import it.sharedmobility.dominio.utente.Utente;

public interface Requisito {

    boolean isSoddisfattoDa(Utente utente);

    String getDescrizione();
}
