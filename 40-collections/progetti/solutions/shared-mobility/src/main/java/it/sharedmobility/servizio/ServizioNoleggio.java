package it.sharedmobility.servizio;

import it.sharedmobility.archivio.ArchivioNoleggi;
import it.sharedmobility.archivio.ArchivioUtenti;
import it.sharedmobility.archivio.ArchivioVeicoli;
import it.sharedmobility.dominio.Posizione;
import it.sharedmobility.dominio.requisito.Requisito;
import it.sharedmobility.dominio.utente.Utente;
import it.sharedmobility.dominio.veicolo.Veicolo;
import it.sharedmobility.eccezione.CreditoInsufficienteException;
import it.sharedmobility.eccezione.NoleggioGiaAttivoException;
import it.sharedmobility.eccezione.RequisitiNonSoddisfattiException;
import it.sharedmobility.noleggio.Noleggio;

import java.util.List;
import java.util.logging.Logger;

public class ServizioNoleggio {

    private static final Logger LOGGER = Logger.getLogger(ServizioNoleggio.class.getName());

    private final ArchivioUtenti archivioUtenti;
    private final ArchivioVeicoli archivioVeicoli;
    private final ArchivioNoleggi archivioNoleggi;

    public ServizioNoleggio(ArchivioUtenti archivioUtenti, ArchivioVeicoli archivioVeicoli,
                            ArchivioNoleggi archivioNoleggi) {
        this.archivioUtenti = archivioUtenti;
        this.archivioVeicoli = archivioVeicoli;
        this.archivioNoleggi = archivioNoleggi;
    }

    public Noleggio noleggia(int idUtente, int idVeicolo) {
        Utente utente = archivioUtenti.trova(idUtente);
        Veicolo veicolo = archivioVeicoli.trova(idVeicolo);

        if (archivioNoleggi.haNoleggioAttivo(utente)) {
            throw new NoleggioGiaAttivoException(utente);
        }
        List<Requisito> mancanti = veicolo.requisitiMancanti(utente);
        if (!mancanti.isEmpty()) {
            throw new RequisitiNonSoddisfattiException(mancanti);
        }
        int costoMinimo = Noleggio.costoMinimo(veicolo);
        if (utente.getCreditoCentesimi() < costoMinimo) {
            throw new CreditoInsufficienteException(utente.getCreditoCentesimi(), costoMinimo);
        }

        veicolo.avviaNoleggio();
        Noleggio noleggio = new Noleggio(archivioNoleggi.prossimoId(), utente, veicolo);
        archivioNoleggi.salva(noleggio);
        LOGGER.info("Avviato " + noleggio);
        return noleggio;
    }

    public Noleggio restituisci(int idNoleggio, int minuti, Posizione arrivo) {
        Noleggio noleggio = archivioNoleggi.trova(idNoleggio);
        noleggio.chiudi(minuti, arrivo);
        LOGGER.info("Chiuso " + noleggio + " · costo " + noleggio.getCosto() + " centesimi");
        return noleggio;
    }
}
