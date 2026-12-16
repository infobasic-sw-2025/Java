package controller;

import dao.AbitazioneDao;
import dao.HostDao;
import dao.PrenotazioneDao;
import exception.ResourceNotFoundException;
import io.javalin.http.Context;
import model.Abitazione;
import model.Host;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.*;
import java.util.stream.Collectors;

/**
 * Controller REST per la gestione degli host.
 */
public class HostController {
    private static final Logger logger = LoggerFactory.getLogger(HostController.class);
    private final HostDao hostDao = HostDao.getInstance();
    private final AbitazioneDao abitazioneDao = AbitazioneDao.getInstance();
    private final PrenotazioneDao prenotazioneDao = PrenotazioneDao.getInstance();

    public void getAll(Context ctx) {
        logger.info("GET /hosts - Recupero tutti gli host");
        List<Host> hosts = hostDao.findAll();
        ctx.json(hosts);
    }

    public void getById(Context ctx) {
        Long id = Long.parseLong(ctx.pathParam("id"));
        logger.info("GET /hosts/{} - Recupero host", id);

        Host host = hostDao.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Host", id));
        ctx.json(host);
    }

    public void create(Context ctx) {
        logger.info("POST /hosts - Creazione host");
        Host host = ctx.bodyAsClass(Host.class);
        Host saved = hostDao.save(host);
        ctx.status(201).json(saved);
    }

    public void delete(Context ctx) {
        Long id = Long.parseLong(ctx.pathParam("id"));
        logger.info("DELETE /hosts/{} - Eliminazione host", id);
        hostDao.delete(id);
        ctx.status(204);
    }

    /**
     * GET /hosts/{codice}/abitazioni
     * Ottiene le abitazioni corrispondenti ad un certo codice host.
     */
    public void getAbitazioniByCodiceHost(Context ctx) {
        String codiceHost = ctx.pathParam("codice");
        logger.info("GET /hosts/{}/abitazioni - Recupero abitazioni per codice host", codiceHost);

        // Verifica che l'host esista
        hostDao.findByCodiceHost(codiceHost)
                .orElseThrow(() -> new ResourceNotFoundException("Host", codiceHost));

        List<Abitazione> abitazioni = abitazioneDao.findByCodiceHost(codiceHost);
        ctx.json(abitazioni);
    }

    /**
     * GET /hosts/super-hosts
     * Ottiene tutti i super-host (host con >= 100 prenotazioni).
     */
    public void getAllSuperHosts(Context ctx) {
        logger.info("GET /hosts/super-hosts - Recupero tutti i super-host");
        List<Host> superHosts = hostDao.findAllSuperHost();
        ctx.json(superHosts);
    }

    /**
     * GET /hosts/top-ultimo-mese
     * Ottiene gli host con più prenotazioni nell'ultimo mese.
     */
    public void getHostConPiuPrenotazioniUltimoMese(Context ctx) {
        logger.info("GET /hosts/top-ultimo-mese - Recupero host con più prenotazioni");

        // Conta prenotazioni per abitazione nell'ultimo mese
        Map<Long, Long> prenotazioniPerAbitazione = prenotazioneDao.countPrenotazioniPerAbitazioneUltimoMese();

        // Raggruppa per host (attraverso le abitazioni)
        Map<String, Long> prenotazioniPerHost = new HashMap<>();
        for (Map.Entry<Long, Long> entry : prenotazioniPerAbitazione.entrySet()) {
            abitazioneDao.findById(entry.getKey()).ifPresent(abitazione -> {
                String codiceHost = abitazione.getCodiceHost();
                prenotazioniPerHost.merge(codiceHost, entry.getValue(), Long::sum);
            });
        }

        // Ordina e restituisci gli host
        List<Host> hostsOrdinati = prenotazioniPerHost.entrySet().stream()
                .sorted(Map.Entry.<String, Long>comparingByValue().reversed())
                .map(entry -> hostDao.findByCodiceHost(entry.getKey()).orElse(null))
                .filter(Objects::nonNull)
                .collect(Collectors.toList());

        ctx.json(hostsOrdinati);
    }
}
