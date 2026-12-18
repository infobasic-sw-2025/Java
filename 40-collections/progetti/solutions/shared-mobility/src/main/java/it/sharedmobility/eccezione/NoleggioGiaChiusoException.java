package it.sharedmobility.eccezione;

public class NoleggioGiaChiusoException extends SharedMobilityException {

    public NoleggioGiaChiusoException(int idNoleggio) {
        super("il noleggio " + idNoleggio + " è già chiuso");
    }
}
