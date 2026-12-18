package it.sharedmobility.dominio.veicolo;

import it.sharedmobility.dominio.Posizione;

public abstract class VeicoloACarburante extends VeicoloAMotore implements Targato {

    private final String targa;

    protected VeicoloACarburante(int id, String targa, Posizione posizione) {
        super(id, posizione);
        if (targa == null || targa.isBlank()) {
            throw new IllegalArgumentException("La targa è obbligatoria");
        }
        this.targa = targa.strip().toUpperCase();
    }

    @Override
    public String getTarga() {
        return targa;
    }

    @Override
    public String getTipoEnergia() {
        return "carburante";
    }

    @Override
    public String toString() {
        return super.toString() + " targa " + targa;
    }
}
