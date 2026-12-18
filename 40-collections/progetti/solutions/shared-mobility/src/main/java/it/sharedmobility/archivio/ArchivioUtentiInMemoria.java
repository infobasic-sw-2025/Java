package it.sharedmobility.archivio;

import it.sharedmobility.dominio.utente.Utente;

import java.util.HashSet;
import java.util.Set;

public class ArchivioUtentiInMemoria extends ArchivioInMemoria<Utente> implements ArchivioUtenti {

    private final Set<String> codiciFiscali = new HashSet<>();

    @Override
    protected int idDi(Utente utente) {
        return utente.getId();
    }

    @Override
    protected String nomeRisorsa() {
        return "Utente";
    }

    @Override
    public Utente salva(Utente utente) {
        super.salva(utente);
        codiciFiscali.add(utente.getCodiceFiscale());
        return utente;
    }

    @Override
    public boolean esisteCodiceFiscale(String codiceFiscale) {
        return codiceFiscale != null && codiciFiscali.contains(codiceFiscale.toUpperCase());
    }
}
