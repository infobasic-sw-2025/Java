package it.sharedmobility.eccezione;

import it.sharedmobility.dominio.requisito.Requisito;

import java.util.ArrayList;
import java.util.List;

public class RequisitiNonSoddisfattiException extends SharedMobilityException {

    public RequisitiNonSoddisfattiException(List<Requisito> mancanti) {
        super("mancano i requisiti: " + descrivi(mancanti));
    }

    private static String descrivi(List<Requisito> mancanti) {
        List<String> descrizioni = new ArrayList<>();
        for (Requisito requisito : mancanti) {
            descrizioni.add(requisito.getDescrizione());
        }
        return String.join(", ", descrizioni);
    }
}
