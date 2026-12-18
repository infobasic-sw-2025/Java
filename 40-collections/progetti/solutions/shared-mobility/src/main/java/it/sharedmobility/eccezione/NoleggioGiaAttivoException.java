package it.sharedmobility.eccezione;

import it.sharedmobility.dominio.utente.Utente;

public class NoleggioGiaAttivoException extends SharedMobilityException {

    public NoleggioGiaAttivoException(Utente utente) {
        super(utente + " ha già un noleggio in corso");
    }
}
