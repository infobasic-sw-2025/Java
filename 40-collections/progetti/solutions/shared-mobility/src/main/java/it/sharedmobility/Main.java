package it.sharedmobility;

import it.sharedmobility.archivio.ArchivioNoleggiInMemoria;
import it.sharedmobility.archivio.ArchivioUtentiInMemoria;
import it.sharedmobility.archivio.ArchivioVeicoliInMemoria;
import it.sharedmobility.dominio.Importo;
import it.sharedmobility.dominio.Posizione;
import it.sharedmobility.dominio.utente.CategoriaPatente;
import it.sharedmobility.dominio.utente.Utente;
import it.sharedmobility.dominio.veicolo.Alimentato;
import it.sharedmobility.dominio.veicolo.Veicolo;
import it.sharedmobility.eccezione.SharedMobilityException;
import it.sharedmobility.noleggio.Noleggio;
import it.sharedmobility.servizio.ServizioFlotta;
import it.sharedmobility.servizio.ServizioNoleggio;
import it.sharedmobility.servizio.ServizioUtenti;

import java.time.LocalDate;
import java.util.List;
import java.util.Set;

public class Main {

    public static void main(String[] args) {
        ArchivioUtentiInMemoria archivioUtenti = new ArchivioUtentiInMemoria();
        ArchivioVeicoliInMemoria archivioVeicoli = new ArchivioVeicoliInMemoria();
        ArchivioNoleggiInMemoria archivioNoleggi = new ArchivioNoleggiInMemoria();

        ServizioUtenti servizioUtenti = new ServizioUtenti(archivioUtenti);
        ServizioFlotta servizioFlotta = new ServizioFlotta(archivioVeicoli);
        ServizioNoleggio servizioNoleggio = new ServizioNoleggio(archivioUtenti, archivioVeicoli, archivioNoleggi);

        Posizione duomo = new Posizione(45.4642, 9.1900);
        Posizione navigli = new Posizione(45.4520, 9.1750);

        Veicolo panda = servizioFlotta.aggiungiAutomobile("AB123CD", duomo);
        Veicolo ducato = servizioFlotta.aggiungiFurgoncino("EF456GH", duomo);
        Veicolo vespa = servizioFlotta.aggiungiScooter("XY12345", navigli);
        Veicolo bici = servizioFlotta.aggiungiBicicletta(navigli);
        Veicolo monopattino = servizioFlotta.aggiungiMonopattino(duomo);

        Utente anna = servizioUtenti.registra("Anna", "Rossi", LocalDate.of(1995, 3, 12),
                "RSSNNA95C52F205X", Set.of(CategoriaPatente.B), false);
        Utente luca = servizioUtenti.registra("Luca", "Bianchi", LocalDate.of(2001, 7, 4),
                "BNCLCU01L04F205Y", Set.of(CategoriaPatente.A, CategoriaPatente.B), true);

        servizioUtenti.ricaricaCredito(anna.getId(), 2000);
        servizioUtenti.ricaricaCredito(luca.getId(), 300);

        stampaDisponibili("Veicoli disponibili", servizioFlotta.cercaDisponibili());

        Noleggio noleggioAnna = servizioNoleggio.noleggia(anna.getId(), panda.getId());
        System.out.println("Anna noleggia: " + noleggioAnna.getVeicolo());

        try {
            servizioNoleggio.noleggia(luca.getId(), panda.getId());
        } catch (SharedMobilityException e) {
            System.out.println("Luca non può noleggiare la stessa auto: " + e.getMessage());
        }
        try {
            servizioNoleggio.noleggia(anna.getId(), ducato.getId());
        } catch (SharedMobilityException e) {
            System.out.println("Anna non può noleggiare il furgoncino: " + e.getMessage());
        }

        Noleggio chiuso = servizioNoleggio.restituisci(noleggioAnna.getId(), 3, navigli);
        System.out.println("Anna restituisce dopo 3 minuti, paga il minimo: " + Importo.formatta(chiuso.getCosto()));
        System.out.println("Credito di Anna: " + Importo.formatta(anna.getCreditoCentesimi()));
        try {
            servizioNoleggio.noleggia(anna.getId(), bici.getId());
        } catch (SharedMobilityException e) {
            System.out.println("Anna non può noleggiare la bici: " + e.getMessage());
        }

        Noleggio noleggioLuca = servizioNoleggio.noleggia(luca.getId(), vespa.getId());
        chiuso = servizioNoleggio.restituisci(noleggioLuca.getId(), 20, duomo);
        System.out.println("Luca usa lo scooter per 20 minuti: " + Importo.formatta(chiuso.getCosto()));
        System.out.println("Carburante dello scooter: " + ((Alimentato) vespa).getLivelloEnergia() + "%");
        System.out.println("Credito di Luca: " + Importo.formatta(luca.getCreditoCentesimi()));

        try {
            servizioNoleggio.noleggia(luca.getId(), monopattino.getId());
        } catch (SharedMobilityException e) {
            System.out.println("Luca non può noleggiare il monopattino: " + e.getMessage());
        }
        try {
            servizioUtenti.registra("Anna", "Rossi", LocalDate.of(1995, 3, 12),
                    "RSSNNA95C52F205X", Set.of(), false);
        } catch (SharedMobilityException e) {
            System.out.println("Seconda registrazione rifiutata: " + e.getMessage());
        }

        servizioFlotta.rifornisci(vespa.getId());
        stampaDisponibili("Veicoli disponibili alla fine", servizioFlotta.cercaDisponibili());
    }

    private static void stampaDisponibili(String titolo, List<Veicolo> veicoli) {
        System.out.println();
        System.out.println(titolo + ":");
        for (Veicolo veicolo : veicoli) {
            String riga = "  " + veicolo + " · " + Importo.formatta(veicolo.getTariffaAlMinuto()) + "/min";
            if (veicolo instanceof Alimentato alimentato) {
                riga += " · " + alimentato.getTipoEnergia() + " " + alimentato.getLivelloEnergia() + "%";
            }
            System.out.println(riga);
        }
        System.out.println();
    }
}
