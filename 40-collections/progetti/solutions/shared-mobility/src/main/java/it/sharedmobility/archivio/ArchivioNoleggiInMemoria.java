package it.sharedmobility.archivio;

import it.sharedmobility.dominio.utente.Utente;
import it.sharedmobility.noleggio.Noleggio;

public class ArchivioNoleggiInMemoria extends ArchivioInMemoria<Noleggio> implements ArchivioNoleggi {

    @Override
    protected int idDi(Noleggio noleggio) {
        return noleggio.getId();
    }

    @Override
    protected String nomeRisorsa() {
        return "Noleggio";
    }

    @Override
    public boolean haNoleggioAttivo(Utente utente) {
        for (Noleggio noleggio : tutti()) {
            if (noleggio.isAttivo() && noleggio.getUtente().equals(utente)) {
                return true;
            }
        }
        return false;
    }
}
