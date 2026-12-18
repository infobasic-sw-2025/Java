package it.sharedmobility.servizio;

import it.sharedmobility.archivio.ArchivioVeicoli;
import it.sharedmobility.dominio.Posizione;
import it.sharedmobility.dominio.veicolo.Alimentato;
import it.sharedmobility.dominio.veicolo.Automobile;
import it.sharedmobility.dominio.veicolo.Bicicletta;
import it.sharedmobility.dominio.veicolo.Furgoncino;
import it.sharedmobility.dominio.veicolo.MonopattinoElettrico;
import it.sharedmobility.dominio.veicolo.Scooter;
import it.sharedmobility.dominio.veicolo.Veicolo;

import java.util.ArrayList;
import java.util.List;

public class ServizioFlotta {

    private final ArchivioVeicoli archivioVeicoli;

    public ServizioFlotta(ArchivioVeicoli archivioVeicoli) {
        this.archivioVeicoli = archivioVeicoli;
    }

    public Veicolo aggiungiAutomobile(String targa, Posizione posizione) {
        return archivioVeicoli.salva(new Automobile(archivioVeicoli.prossimoId(), targa, posizione));
    }

    public Veicolo aggiungiFurgoncino(String targa, Posizione posizione) {
        return archivioVeicoli.salva(new Furgoncino(archivioVeicoli.prossimoId(), targa, posizione));
    }

    public Veicolo aggiungiScooter(String targa, Posizione posizione) {
        return archivioVeicoli.salva(new Scooter(archivioVeicoli.prossimoId(), targa, posizione));
    }

    public Veicolo aggiungiBicicletta(Posizione posizione) {
        return archivioVeicoli.salva(new Bicicletta(archivioVeicoli.prossimoId(), posizione));
    }

    public Veicolo aggiungiMonopattino(Posizione posizione) {
        return archivioVeicoli.salva(new MonopattinoElettrico(archivioVeicoli.prossimoId(), posizione));
    }

    public List<Veicolo> cercaDisponibili() {
        return archivioVeicoli.disponibili();
    }

    public List<Veicolo> cercaDisponibili(String tipo) {
        List<Veicolo> risultato = new ArrayList<>();
        for (Veicolo veicolo : archivioVeicoli.disponibili()) {
            if (veicolo.getTipo().equalsIgnoreCase(tipo)) {
                risultato.add(veicolo);
            }
        }
        return risultato;
    }

    public void rifornisci(int idVeicolo) {
        Veicolo veicolo = archivioVeicoli.trova(idVeicolo);
        if (!(veicolo instanceof Alimentato alimentato)) {
            throw new IllegalArgumentException(veicolo.getTipo() + " non ha bisogno di rifornimento");
        }
        alimentato.rifornisci();
    }
}
