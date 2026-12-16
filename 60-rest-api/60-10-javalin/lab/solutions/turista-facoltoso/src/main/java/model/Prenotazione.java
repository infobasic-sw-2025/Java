package model;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

/**
 * Rappresenta una prenotazione effettuata da un utente per un'abitazione.
 */
public class Prenotazione {
    private Long id;
    private LocalDate dataInizio;
    private LocalDate dataFine;
    private Long abitazioneId;
    private Long userId;

    public Prenotazione() {}

    public Prenotazione(Long id, LocalDate dataInizio, LocalDate dataFine,
                        Long abitazioneId, Long userId) {
        this.id = id;
        this.dataInizio = dataInizio;
        this.dataFine = dataFine;
        this.abitazioneId = abitazioneId;
        this.userId = userId;
    }

    // Getters e Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDate getDataInizio() {
        return dataInizio;
    }

    public void setDataInizio(LocalDate dataInizio) {
        this.dataInizio = dataInizio;
    }

    public LocalDate getDataFine() {
        return dataFine;
    }

    public void setDataFine(LocalDate dataFine) {
        this.dataFine = dataFine;
    }

    public Long getAbitazioneId() {
        return abitazioneId;
    }

    public void setAbitazioneId(Long abitazioneId) {
        this.abitazioneId = abitazioneId;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    /**
     * Calcola il numero di giorni della prenotazione.
     */
    public long getNumeroGiorni() {
        return ChronoUnit.DAYS.between(dataInizio, dataFine);
    }

    @Override
    public String toString() {
        return "Prenotazione{id=" + id + ", dataInizio=" + dataInizio +
               ", dataFine=" + dataFine + ", abitazioneId=" + abitazioneId + "}";
    }
}
