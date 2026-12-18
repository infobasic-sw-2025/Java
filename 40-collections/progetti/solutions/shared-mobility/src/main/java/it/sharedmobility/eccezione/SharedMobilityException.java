package it.sharedmobility.eccezione;

public abstract class SharedMobilityException extends RuntimeException {

    protected SharedMobilityException(String messaggio) {
        super(messaggio);
    }
}
