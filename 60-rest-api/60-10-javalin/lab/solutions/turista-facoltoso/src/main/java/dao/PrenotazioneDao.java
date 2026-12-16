package dao;

import model.Prenotazione;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

/**
 * DAO per la gestione delle prenotazioni.
 * Implementa pattern Singleton e contiene la logica per le query complesse.
 */
public class PrenotazioneDao {
    private static final Logger logger = LoggerFactory.getLogger(PrenotazioneDao.class);
    private static PrenotazioneDao instance;
    private Map<Long, Prenotazione> prenotazioni;
    private Long nextId;

    private PrenotazioneDao() {
        this.prenotazioni = new HashMap<>();
        this.nextId = 1L;
    }

    public static synchronized PrenotazioneDao getInstance() {
        if (instance == null) {
            instance = new PrenotazioneDao();
        }
        return instance;
    }

    public Prenotazione save(Prenotazione prenotazione) {
        if (prenotazione.getId() == null) {
            prenotazione.setId(nextId++);
        }
        prenotazioni.put(prenotazione.getId(), prenotazione);
        logger.info("Prenotazione salvata: {}", prenotazione);
        return prenotazione;
    }

    public Optional<Prenotazione> findById(Long id) {
        return Optional.ofNullable(prenotazioni.get(id));
    }

    public List<Prenotazione> findAll() {
        return new ArrayList<>(prenotazioni.values());
    }

    /**
     * Trova l'ultima prenotazione di un utente (ordinata per data inizio).
     */
    public Optional<Prenotazione> findUltimaByUserId(Long userId) {
        return prenotazioni.values().stream()
                .filter(p -> p.getUserId().equals(userId))
                .max(Comparator.comparing(Prenotazione::getDataInizio));
    }

    /**
     * Trova le prenotazioni dell'ultimo mese.
     */
    public List<Prenotazione> findPrenotazioniUltimoMese() {
        LocalDate unMeseFa = LocalDate.now().minusMonths(1);
        return prenotazioni.values().stream()
                .filter(p -> p.getDataInizio().isAfter(unMeseFa) || p.getDataInizio().isEqual(unMeseFa))
                .collect(Collectors.toList());
    }

    /**
     * Trova l'abitazione più gettonata nell'ultimo mese.
     * Restituisce l'ID dell'abitazione con più prenotazioni.
     */
    public Optional<Long> findAbitazionePiuGettonataUltimoMese() {
        List<Prenotazione> prenotazioniMese = findPrenotazioniUltimoMese();

        Map<Long, Long> conteggioPerAbitazione = prenotazioniMese.stream()
                .collect(Collectors.groupingBy(
                        Prenotazione::getAbitazioneId,
                        Collectors.counting()
                ));

        return conteggioPerAbitazione.entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey);
    }

    /**
     * Conta le prenotazioni per abitazione nell'ultimo mese.
     * Restituisce una mappa abitazioneId -> conteggio.
     */
    public Map<Long, Long> countPrenotazioniPerAbitazioneUltimoMese() {
        return findPrenotazioniUltimoMese().stream()
                .collect(Collectors.groupingBy(
                        Prenotazione::getAbitazioneId,
                        Collectors.counting()
                ));
    }

    /**
     * Trova i 5 utenti con più giorni prenotati nell'ultimo mese.
     * Restituisce una lista di entry (userId, totaleGiorni) ordinata decrescente.
     */
    public List<Map.Entry<Long, Long>> findTop5UtentiPerGiorniUltimoMese() {
        List<Prenotazione> prenotazioniMese = findPrenotazioniUltimoMese();

        Map<Long, Long> giorniPerUtente = prenotazioniMese.stream()
                .collect(Collectors.groupingBy(
                        Prenotazione::getUserId,
                        Collectors.summingLong(Prenotazione::getNumeroGiorni)
                ));

        return giorniPerUtente.entrySet().stream()
                .sorted(Map.Entry.<Long, Long>comparingByValue().reversed())
                .limit(5)
                .collect(Collectors.toList());
    }

    /**
     * Trova tutte le prenotazioni di un utente.
     */
    public List<Prenotazione> findByUserId(Long userId) {
        return prenotazioni.values().stream()
                .filter(p -> p.getUserId().equals(userId))
                .collect(Collectors.toList());
    }

    /**
     * Trova tutte le prenotazioni per un'abitazione.
     */
    public List<Prenotazione> findByAbitazioneId(Long abitazioneId) {
        return prenotazioni.values().stream()
                .filter(p -> p.getAbitazioneId().equals(abitazioneId))
                .collect(Collectors.toList());
    }

    public void delete(Long id) {
        prenotazioni.remove(id);
        logger.info("Prenotazione eliminata con id: {}", id);
    }

    public void clear() {
        prenotazioni.clear();
        nextId = 1L;
    }
}
