package it.sharedmobility.archivio;

import it.sharedmobility.dominio.utente.Utente;

public interface ArchivioUtenti extends Archivio<Utente> {

    boolean esisteCodiceFiscale(String codiceFiscale);
}
