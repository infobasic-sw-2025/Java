package it.sharedmobility.archivio;

import it.sharedmobility.dominio.veicolo.Veicolo;

import java.util.ArrayList;
import java.util.List;

public class ArchivioVeicoliInMemoria extends ArchivioInMemoria<Veicolo> implements ArchivioVeicoli {

    @Override
    protected int idDi(Veicolo veicolo) {
        return veicolo.getId();
    }

    @Override
    protected String nomeRisorsa() {
        return "Veicolo";
    }

    @Override
    public List<Veicolo> disponibili() {
        List<Veicolo> disponibili = new ArrayList<>();
        for (Veicolo veicolo : tutti()) {
            if (veicolo.isDisponibile()) {
                disponibili.add(veicolo);
            }
        }
        return disponibili;
    }
}
