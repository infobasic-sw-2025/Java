package it.sharedmobility.eccezione;

import it.sharedmobility.dominio.veicolo.Veicolo;

public class VeicoloNonDisponibileException extends SharedMobilityException {

    public VeicoloNonDisponibileException(Veicolo veicolo) {
        super("il veicolo " + veicolo.getId() + " non è disponibile");
    }
}
