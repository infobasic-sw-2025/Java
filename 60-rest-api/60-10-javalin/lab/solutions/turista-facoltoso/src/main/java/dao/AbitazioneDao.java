package dao;

import model.Abitazione;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * DAO per la gestione delle abitazioni.
 * Implementa pattern Singleton.
 */
public class AbitazioneDao {
    private static final Logger logger = LoggerFactory.getLogger(AbitazioneDao.class);
    private static AbitazioneDao instance;
    private Map<Long, Abitazione> abitazioni;
    private Long nextId;

    private AbitazioneDao() {
        this.abitazioni = new HashMap<>();
        this.nextId = 1L;
    }

    public static synchronized AbitazioneDao getInstance() {
        if (instance == null) {
            instance = new AbitazioneDao();
        }
        return instance;
    }

    public Abitazione save(Abitazione abitazione) {
        if (abitazione.getId() == null) {
            abitazione.setId(nextId++);
        }
        abitazioni.put(abitazione.getId(), abitazione);
        logger.info("Abitazione salvata: {}", abitazione);
        return abitazione;
    }

    public Optional<Abitazione> findById(Long id) {
        return Optional.ofNullable(abitazioni.get(id));
    }

    public List<Abitazione> findAll() {
        return new ArrayList<>(abitazioni.values());
    }

    /**
     * Trova tutte le abitazioni di un host dato il suo codice.
     */
    public List<Abitazione> findByCodiceHost(String codiceHost) {
        return abitazioni.values().stream()
                .filter(a -> a.getCodiceHost().equals(codiceHost))
                .collect(Collectors.toList());
    }

    /**
     * Calcola la media dei posti letto di tutte le abitazioni.
     */
    public double calcolaMediaPostiLetto() {
        if (abitazioni.isEmpty()) {
            return 0.0;
        }
        return abitazioni.values().stream()
                .mapToInt(Abitazione::getPostiLetto)
                .average()
                .orElse(0.0);
    }

    public void delete(Long id) {
        abitazioni.remove(id);
        logger.info("Abitazione eliminata con id: {}", id);
    }

    public void clear() {
        abitazioni.clear();
        nextId = 1L;
    }
}
