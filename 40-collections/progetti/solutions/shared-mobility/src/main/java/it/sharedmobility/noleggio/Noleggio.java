package it.sharedmobility.noleggio;

import it.sharedmobility.dominio.Posizione;
import it.sharedmobility.dominio.utente.Utente;
import it.sharedmobility.dominio.veicolo.Veicolo;
import it.sharedmobility.eccezione.NoleggioGiaChiusoException;

public class Noleggio {

    public static final int DURATA_MINIMA_MINUTI = 5;

    private final int id;
    private final Utente utente;
    private final Veicolo veicolo;
    private final int tariffaAlMinuto;
    private boolean attivo;
    private int minutiFatturati;
    private int costo;

    public Noleggio(int id, Utente utente, Veicolo veicolo) {
        if (id <= 0) {
            throw new IllegalArgumentException("L'id deve essere positivo");
        }
        if (utente == null || veicolo == null) {
            throw new IllegalArgumentException("Utente e veicolo sono obbligatori");
        }
        this.id = id;
        this.utente = utente;
        this.veicolo = veicolo;
        this.tariffaAlMinuto = veicolo.getTariffaAlMinuto();
        this.attivo = true;
    }

    public static int costoMinimo(Veicolo veicolo) {
        return veicolo.getTariffaAlMinuto() * DURATA_MINIMA_MINUTI;
    }

    public int chiudi(int minuti, Posizione arrivo) {
        if (!attivo) {
            throw new NoleggioGiaChiusoException(id);
        }
        if (minuti <= 0) {
            throw new IllegalArgumentException("La durata deve essere positiva");
        }
        veicolo.terminaNoleggio(minuti, arrivo);
        minutiFatturati = Math.max(minuti, DURATA_MINIMA_MINUTI);
        costo = tariffaAlMinuto * minutiFatturati;
        utente.addebita(costo);
        attivo = false;
        return costo;
    }

    public int getId() {
        return id;
    }

    public Utente getUtente() {
        return utente;
    }

    public Veicolo getVeicolo() {
        return veicolo;
    }

    public boolean isAttivo() {
        return attivo;
    }

    public int getMinutiFatturati() {
        return minutiFatturati;
    }

    public int getCosto() {
        return costo;
    }

    @Override
    public String toString() {
        String stato = attivo ? "in corso" : minutiFatturati + " min";
        return "Noleggio #" + id + " · " + utente + " · " + veicolo.getTipo() + " #" + veicolo.getId() + " · " + stato;
    }
}
