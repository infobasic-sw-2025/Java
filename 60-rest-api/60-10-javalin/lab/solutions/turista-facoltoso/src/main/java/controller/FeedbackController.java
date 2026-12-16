package controller;

import dao.FeedbackDao;
import exception.ResourceNotFoundException;
import io.javalin.http.Context;
import model.Feedback;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

/**
 * Controller REST per la gestione dei feedback.
 */
public class FeedbackController {
    private static final Logger logger = LoggerFactory.getLogger(FeedbackController.class);
    private final FeedbackDao feedbackDao = FeedbackDao.getInstance();

    public void getAll(Context ctx) {
        logger.info("GET /feedbacks - Recupero tutti i feedback");
        List<Feedback> feedbacks = feedbackDao.findAll();
        ctx.json(feedbacks);
    }

    public void getById(Context ctx) {
        Long id = Long.parseLong(ctx.pathParam("id"));
        logger.info("GET /feedbacks/{} - Recupero feedback", id);

        Feedback feedback = feedbackDao.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Feedback", id));
        ctx.json(feedback);
    }

    public void create(Context ctx) {
        logger.info("POST /feedbacks - Creazione feedback");
        Feedback feedback = ctx.bodyAsClass(Feedback.class);
        Feedback saved = feedbackDao.save(feedback);
        ctx.status(201).json(saved);
    }

    public void delete(Context ctx) {
        Long id = Long.parseLong(ctx.pathParam("id"));
        logger.info("DELETE /feedbacks/{} - Eliminazione feedback", id);
        feedbackDao.delete(id);
        ctx.status(204);
    }

    /**
     * GET /feedbacks/host/{hostId}
     * Ottiene tutti i feedback ricevuti da un host.
     */
    public void getByHostId(Context ctx) {
        Long hostId = Long.parseLong(ctx.pathParam("hostId"));
        logger.info("GET /feedbacks/host/{} - Recupero feedback per host", hostId);

        List<Feedback> feedbacks = feedbackDao.findByHostId(hostId);
        ctx.json(feedbacks);
    }
}
