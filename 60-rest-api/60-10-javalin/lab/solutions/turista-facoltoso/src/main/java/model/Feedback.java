package model;

/**
 * Rappresenta un feedback lasciato da un utente che ha soggiornato presso un'abitazione.
 * Il punteggio va da 1 a 5.
 */
public class Feedback {
    private Long id;
    private String titolo;
    private String testo;
    private int punteggio; // da 1 a 5
    private Long prenotazioneId; // riferimento alla prenotazione
    private Long hostId; // riferimento all'host che riceve il feedback

    public Feedback() {}

    public Feedback(Long id, String titolo, String testo, int punteggio,
                    Long prenotazioneId, Long hostId) {
        this.id = id;
        this.titolo = titolo;
        this.testo = testo;
        setPunteggio(punteggio); // usa il setter per validazione
        this.prenotazioneId = prenotazioneId;
        this.hostId = hostId;
    }

    // Getters e Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitolo() {
        return titolo;
    }

    public void setTitolo(String titolo) {
        this.titolo = titolo;
    }

    public String getTesto() {
        return testo;
    }

    public void setTesto(String testo) {
        this.testo = testo;
    }

    public int getPunteggio() {
        return punteggio;
    }

    public void setPunteggio(int punteggio) {
        if (punteggio < 1 || punteggio > 5) {
            throw new IllegalArgumentException("Il punteggio deve essere compreso tra 1 e 5");
        }
        this.punteggio = punteggio;
    }

    public Long getPrenotazioneId() {
        return prenotazioneId;
    }

    public void setPrenotazioneId(Long prenotazioneId) {
        this.prenotazioneId = prenotazioneId;
    }

    public Long getHostId() {
        return hostId;
    }

    public void setHostId(Long hostId) {
        this.hostId = hostId;
    }

    @Override
    public String toString() {
        return "Feedback{id=" + id + ", titolo='" + titolo + "', punteggio=" + punteggio + "}";
    }
}
