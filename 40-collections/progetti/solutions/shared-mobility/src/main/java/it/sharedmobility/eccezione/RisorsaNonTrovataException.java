package it.sharedmobility.eccezione;

public class RisorsaNonTrovataException extends SharedMobilityException {

    public RisorsaNonTrovataException(String risorsa, int id) {
        super(risorsa + " con id " + id + " non trovato");
    }
}
