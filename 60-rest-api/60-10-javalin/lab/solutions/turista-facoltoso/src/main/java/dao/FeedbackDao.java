package dao;

import model.Feedback;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * DAO per la gestione dei feedback.
 * Implementa pattern Singleton.
 */
public class FeedbackDao {
    private static final Logger logger = LoggerFactory.getLogger(FeedbackDao.class);
    private static FeedbackDao instance;
    private Map<Long, Feedback> feedbacks;
    private Long nextId;

    private FeedbackDao() {
        this.feedbacks = new HashMap<>();
        this.nextId = 1L;
    }

    public static synchronized FeedbackDao getInstance() {
        if (instance == null) {
            instance = new FeedbackDao();
        }
        return instance;
    }

    public Feedback save(Feedback feedback) {
        if (feedback.getId() == null) {
            feedback.setId(nextId++);
        }
        feedbacks.put(feedback.getId(), feedback);
        logger.info("Feedback salvato: {}", feedback);
        return feedback;
    }

    public Optional<Feedback> findById(Long id) {
        return Optional.ofNullable(feedbacks.get(id));
    }

    public List<Feedback> findAll() {
        return new ArrayList<>(feedbacks.values());
    }

    /**
     * Trova tutti i feedback ricevuti da un host.
     */
    public List<Feedback> findByHostId(Long hostId) {
        return feedbacks.values().stream()
                .filter(f -> f.getHostId().equals(hostId))
                .collect(Collectors.toList());
    }

    /**
     * Calcola la media dei punteggi per un host.
     */
    public double calcolaMediaPunteggioHost(Long hostId) {
        return feedbacks.values().stream()
                .filter(f -> f.getHostId().equals(hostId))
                .mapToInt(Feedback::getPunteggio)
                .average()
                .orElse(0.0);
    }

    public void delete(Long id) {
        feedbacks.remove(id);
        logger.info("Feedback eliminato con id: {}", id);
    }

    public void clear() {
        feedbacks.clear();
        nextId = 1L;
    }
}
