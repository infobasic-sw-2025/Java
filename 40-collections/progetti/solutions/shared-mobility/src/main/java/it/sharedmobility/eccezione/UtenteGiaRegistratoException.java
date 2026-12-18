package it.sharedmobility.eccezione;

public class UtenteGiaRegistratoException extends SharedMobilityException {

    public UtenteGiaRegistratoException(String codiceFiscale) {
        super("esiste già un utente con codice fiscale " + codiceFiscale);
    }
}
