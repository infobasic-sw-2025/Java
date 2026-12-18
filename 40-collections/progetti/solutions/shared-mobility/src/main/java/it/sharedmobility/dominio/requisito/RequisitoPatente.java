package it.sharedmobility.dominio.requisito;

import it.sharedmobility.dominio.utente.CategoriaPatente;
import it.sharedmobility.dominio.utente.Utente;

public class RequisitoPatente implements Requisito {

    private final String categoria;

    public RequisitoPatente(String categoria) {
        if (!CategoriaPatente.isValida(categoria)) {
            throw new IllegalArgumentException("Categoria di patente sconosciuta: " + categoria);
        }
        this.categoria = categoria;
    }

    @Override
    public boolean isSoddisfattoDa(Utente utente) {
        return utente.haPatente(categoria);
    }

    @Override
    public String getDescrizione() {
        return "patente " + categoria;
    }
}
