package controller;

import dao.AbitazioneDao;
import dao.HostDao;
import dao.PrenotazioneDao;
import dao.UserDao;
import exception.ResourceNotFoundException;
import io.javalin.http.Context;
import model.Abitazione;
import model.Host;
import model.Prenotazione;
import model.User;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Controller REST per la gestione delle prenotazioni.
 */
public class PrenotazioneController {
    private static final Logger logger = LoggerFactory.getLogger(PrenotazioneController.class);
    private final PrenotazioneDao prenotazioneDao = PrenotazioneDao.getInstance();
    private final UserDao userDao = UserDao.getInstance();
    private final AbitazioneDao abitazioneDao = AbitazioneDao.getInstance();
    private final HostDao hostDao = HostDao.getInstance();

    public void getAll(Context ctx) {
        logger.info("GET /prenotazioni - Recupero tutte le prenotazioni");
        List<Prenotazione> prenotazioni = prenotazioneDao.findAll();
        ctx.json(prenotazioni);
    }

    public void getById(Context ctx) {
        Long id = Long.parseLong(ctx.pathParam("id"));
        logger.info("GET /prenotazioni/{} - Recupero prenotazione", id);

        Prenotazione prenotazione = prenotazioneDao.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Prenotazione", id));
        ctx.json(prenotazione);
    }

    public void create(Context ctx) {
        logger.info("POST /prenotazioni - Creazione prenotazione");
        Prenotazione prenotazione = ctx.bodyAsClass(Prenotazione.class);

        // Verifica che utente e abitazione esistano
        userDao.findById(prenotazione.getUserId())
                .orElseThrow(() -> new ResourceNotFoundException("User", prenotazione.getUserId()));
        Abitazione abitazione = abitazioneDao.findById(prenotazione.getAbitazioneId())
                .orElseThrow(() -> new ResourceNotFoundException("Abitazione", prenotazione.getAbitazioneId()));

        // Incrementa il contatore prenotazioni dell'host
        hostDao.findByCodiceHost(abitazione.getCodiceHost())
                .ifPresent(Host::incrementaPrenotazioni);

        Prenotazione saved = prenotazioneDao.save(prenotazione);
        ctx.status(201).json(saved);
    }

    public void delete(Context ctx) {
        Long id = Long.parseLong(ctx.pathParam("id"));
        logger.info("DELETE /prenotazioni/{} - Eliminazione prenotazione", id);
        prenotazioneDao.delete(id);
        ctx.status(204);
    }

    /**
     * GET /prenotazioni/ultima/user/{userId}
     * Ottiene l'ultima prenotazione dato un id utente.
     */
    public void getUltimaByUserId(Context ctx) {
        Long userId = Long.parseLong(ctx.pathParam("userId"));
        logger.info("GET /prenotazioni/ultima/user/{} - Recupero ultima prenotazione utente", userId);

        // Verifica che l'utente esista
        userDao.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User", userId));

        Prenotazione prenotazione = prenotazioneDao.findUltimaByUserId(userId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Nessuna prenotazione trovata per l'utente con id: " + userId));

        ctx.json(prenotazione);
    }

    /**
     * GET /prenotazioni/top-utenti
     * Ottiene i 5 utenti con più giorni prenotati nell'ultimo mese.
     */
    public void getTop5UtentiPerGiorni(Context ctx) {
        logger.info("GET /prenotazioni/top-utenti - Recupero top 5 utenti per giorni prenotati");

        List<Map.Entry<Long, Long>> top5 = prenotazioneDao.findTop5UtentiPerGiorniUltimoMese();

        List<Map<String, Object>> result = top5.stream()
                .map(entry -> {
                    Map<String, Object> item = new HashMap<>();
                    User user = userDao.findById(entry.getKey()).orElse(null);
                    item.put("userId", entry.getKey());
                    item.put("utente", user);
                    item.put("giorniPrenotati", entry.getValue());
                    return item;
                })
                .collect(Collectors.toList());

        ctx.json(result);
    }
}
