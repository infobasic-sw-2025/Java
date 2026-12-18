package it.sharedmobility.archivio;

import it.sharedmobility.dominio.utente.Utente;
import it.sharedmobility.noleggio.Noleggio;

public interface ArchivioNoleggi extends Archivio<Noleggio> {

    boolean haNoleggioAttivo(Utente utente);
}
