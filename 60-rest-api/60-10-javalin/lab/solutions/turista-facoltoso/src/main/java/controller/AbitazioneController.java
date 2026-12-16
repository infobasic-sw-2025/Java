package controller;

import dao.AbitazioneDao;
import dao.PrenotazioneDao;
import exception.ResourceNotFoundException;
import io.javalin.http.Context;
import model.Abitazione;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * Controller REST per la gestione delle abitazioni.
 */
public class AbitazioneController {
    private static final Logger logger = LoggerFactory.getLogger(AbitazioneController.class);
    private final AbitazioneDao abitazioneDao = AbitazioneDao.getInstance();
    private final PrenotazioneDao prenotazioneDao = PrenotazioneDao.getInstance();

    public void getAll(Context ctx) {
        logger.info("GET /abitazioni - Recupero tutte le abitazioni");
        List<Abitazione> abitazioni = abitazioneDao.findAll();
        ctx.json(abitazioni);
    }

    public void getById(Context ctx) {
        Long id = Long.parseLong(ctx.pathParam("id"));
        logger.info("GET /abitazioni/{} - Recupero abitazione", id);

        Abitazione abitazione = abitazioneDao.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Abitazione", id));
        ctx.json(abitazione);
    }

    public void create(Context ctx) {
        logger.info("POST /abitazioni - Creazione abitazione");
        Abitazione abitazione = ctx.bodyAsClass(Abitazione.class);
        Abitazione saved = abitazioneDao.save(abitazione);
        ctx.status(201).json(saved);
    }

    public void delete(Context ctx) {
        Long id = Long.parseLong(ctx.pathParam("id"));
        logger.info("DELETE /abitazioni/{} - Eliminazione abitazione", id);
        abitazioneDao.delete(id);
        ctx.status(204);
    }

    /**
     * GET /abitazioni/piu-gettonata
     * Ottiene l'abitazione più gettonata nell'ultimo mese.
     */
    public void getAbitazionePiuGettonata(Context ctx) {
        logger.info("GET /abitazioni/piu-gettonata - Recupero abitazione più gettonata");

        Optional<Long> abitazioneIdOpt = prenotazioneDao.findAbitazionePiuGettonataUltimoMese();

        if (abitazioneIdOpt.isEmpty()) {
            ctx.json(Map.of("message", "Nessuna prenotazione nell'ultimo mese"));
            return;
        }

        Abitazione abitazione = abitazioneDao.findById(abitazioneIdOpt.get())
                .orElseThrow(() -> new ResourceNotFoundException("Abitazione", abitazioneIdOpt.get()));

        ctx.json(abitazione);
    }

    /**
     * GET /abitazioni/media-posti-letto
     * Ottiene il numero medio di posti letto calcolato su tutte le abitazioni.
     */
    public void getMediaPostiLetto(Context ctx) {
        logger.info("GET /abitazioni/media-posti-letto - Calcolo media posti letto");
        double media = abitazioneDao.calcolaMediaPostiLetto();

        Map<String, Object> response = new HashMap<>();
        response.put("mediaPostiLetto", media);
        response.put("totaleAbitazioni", abitazioneDao.findAll().size());

        ctx.json(response);
    }
}
