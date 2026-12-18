package it.sharedmobility.dominio.veicolo;

import it.sharedmobility.dominio.Posizione;
import it.sharedmobility.dominio.requisito.Requisito;
import it.sharedmobility.dominio.utente.Utente;
import it.sharedmobility.eccezione.VeicoloNonDisponibileException;

import java.util.ArrayList;
import java.util.List;

public abstract class Veicolo {

    private final int id;
    private Posizione posizione;
    private boolean noleggiato;

    protected Veicolo(int id, Posizione posizione) {
        if (id <= 0) {
            throw new IllegalArgumentException("L'id deve essere positivo");
        }
        if (posizione == null) {
            throw new IllegalArgumentException("La posizione è obbligatoria");
        }
        this.id = id;
        this.posizione = posizione;
    }

    public abstract String getTipo();

    public abstract int getTariffaAlMinuto();

    public abstract List<Requisito> getRequisiti();

    public List<Requisito> requisitiMancanti(Utente utente) {
        List<Requisito> mancanti = new ArrayList<>();
        for (Requisito requisito : getRequisiti()) {
            if (!requisito.isSoddisfattoDa(utente)) {
                mancanti.add(requisito);
            }
        }
        return mancanti;
    }

    public boolean isDisponibile() {
        return !noleggiato && isPronto();
    }

    protected boolean isPronto() {
        return true;
    }

    public void avviaNoleggio() {
        if (!isDisponibile()) {
            throw new VeicoloNonDisponibileException(this);
        }
        noleggiato = true;
    }

    public void terminaNoleggio(int minuti, Posizione arrivo) {
        if (!noleggiato) {
            throw new IllegalStateException("Il veicolo " + id + " non è noleggiato");
        }
        if (arrivo == null) {
            throw new IllegalArgumentException("La posizione di arrivo è obbligatoria");
        }
        registraUtilizzo(minuti);
        posizione = arrivo;
        noleggiato = false;
    }

    protected void registraUtilizzo(int minuti) {
    }

    public int getId() {
        return id;
    }

    public Posizione getPosizione() {
        return posizione;
    }

    public boolean isNoleggiato() {
        return noleggiato;
    }

    @Override
    public boolean equals(Object altro) {
        if (this == altro) {
            return true;
        }
        if (!(altro instanceof Veicolo veicolo)) {
            return false;
        }
        return id == veicolo.id;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(id);
    }

    @Override
    public String toString() {
        return getTipo() + " #" + id + " in " + posizione;
    }
}
