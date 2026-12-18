package it.sharedmobility.eccezione;

import it.sharedmobility.dominio.Importo;

public class CreditoInsufficienteException extends SharedMobilityException {

    public CreditoInsufficienteException(int disponibile, int richiesto) {
        super("credito insufficiente: servono almeno " + Importo.formatta(richiesto)
                + ", disponibili " + Importo.formatta(disponibile));
    }
}
