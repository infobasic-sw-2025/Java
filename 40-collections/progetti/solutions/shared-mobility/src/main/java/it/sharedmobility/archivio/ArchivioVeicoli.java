package it.sharedmobility.archivio;

import it.sharedmobility.dominio.veicolo.Veicolo;

import java.util.List;

public interface ArchivioVeicoli extends Archivio<Veicolo> {

    List<Veicolo> disponibili();
}
