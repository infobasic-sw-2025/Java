package model;

/**
 * Host estende User e rappresenta un utente approvato per affittare abitazioni.
 * Un host ha un codice identificativo e diventa super-host se ha ricevuto >= 100 prenotazioni.
 */
public class Host extends User {
    private String codiceHost;
    private int totalePrenotazioniRicevute;

    public Host() {
        super();
    }

    public Host(Long id, String nome, String cognome, String email, String indirizzo, String codiceHost) {
        super(id, nome, cognome, email, indirizzo);
        this.codiceHost = codiceHost;
        this.totalePrenotazioniRicevute = 0;
    }

    public String getCodiceHost() {
        return codiceHost;
    }

    public void setCodiceHost(String codiceHost) {
        this.codiceHost = codiceHost;
    }

    public int getTotalePrenotazioniRicevute() {
        return totalePrenotazioniRicevute;
    }

    public void setTotalePrenotazioniRicevute(int totalePrenotazioniRicevute) {
        this.totalePrenotazioniRicevute = totalePrenotazioniRicevute;
    }

    public void incrementaPrenotazioni() {
        this.totalePrenotazioniRicevute++;
    }

    /**
     * Un host è super-host se ha ricevuto almeno 100 prenotazioni.
     */
    public boolean isSuperHost() {
        return this.totalePrenotazioniRicevute >= 100;
    }

    @Override
    public String toString() {
        return "Host{codiceHost='" + codiceHost + "', superHost=" + isSuperHost() +
               ", " + super.toString() + "}";
    }
}
