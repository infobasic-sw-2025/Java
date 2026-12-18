package it.sharedmobility.servizio;

import it.sharedmobility.archivio.ArchivioUtenti;
import it.sharedmobility.dominio.utente.Utente;
import it.sharedmobility.eccezione.UtenteGiaRegistratoException;

import java.time.LocalDate;
import java.util.Set;
import java.util.logging.Logger;

public class ServizioUtenti {

    private static final Logger LOGGER = Logger.getLogger(ServizioUtenti.class.getName());

    private final ArchivioUtenti archivioUtenti;

    public ServizioUtenti(ArchivioUtenti archivioUtenti) {
        this.archivioUtenti = archivioUtenti;
    }

    public Utente registra(String nome, String cognome, LocalDate dataDiNascita,
                           String codiceFiscale, Set<String> patenti, boolean haCasco) {
        if (archivioUtenti.esisteCodiceFiscale(codiceFiscale)) {
            throw new UtenteGiaRegistratoException(codiceFiscale);
        }
        Utente utente = new Utente(archivioUtenti.prossimoId(), nome, cognome, dataDiNascita,
                codiceFiscale, patenti, haCasco);
        archivioUtenti.salva(utente);
        LOGGER.info("Registrato " + utente);
        return utente;
    }

    public void ricaricaCredito(int idUtente, int centesimi) {
        Utente utente = archivioUtenti.trova(idUtente);
        utente.ricaricaCredito(centesimi);
        LOGGER.info("Ricarica di " + centesimi + " centesimi per " + utente);
    }

    public Utente trova(int idUtente) {
        return archivioUtenti.trova(idUtente);
    }
}
