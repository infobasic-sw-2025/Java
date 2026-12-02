// Esercizio 12 · Agenda dei compiti
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class AgendaCompiti {
    private List<Compito> compiti = new ArrayList<>();

    public void aggiungi(Compito c) {
        compiti.add(c);
    }

    public boolean segnaFatto(String descrizione) {
        for (Compito c : compiti) {
            if (c.getDescrizione().equals(descrizione)) {
                c.segnaFatto();
                return true;
            }
        }
        return false;
    }

    public List<Compito> daFare() {
        List<Compito> risultato = new ArrayList<>();
        for (Compito c : compiti) {
            if (!c.isFatto()) {
                risultato.add(c);
            }
        }
        return risultato;
    }

    public List<Compito> perMateria(String materia) {
        List<Compito> risultato = new ArrayList<>();
        for (Compito c : compiti) {
            if (c.getMateria().equals(materia)) {
                risultato.add(c);
            }
        }
        return risultato;
    }

    // Il compito da fare con meno giorni; null se non c'è niente da fare
    public Compito piuUrgente() {
        Compito urgente = null;
        for (Compito c : daFare()) {
            if (urgente == null || c.getGiorni() < urgente.getGiorni()) {
                urgente = c;
            }
        }
        return urgente;
    }

    // Rimozione durante il ciclo: serve l'Iterator
    public int rimuoviFatti() {
        int tolti = 0;
        Iterator<Compito> it = compiti.iterator();
        while (it.hasNext()) {
            if (it.next().isFatto()) {
                it.remove();
                tolti++;
            }
        }
        return tolti;
    }

    public void stampa() {
        System.out.println("Agenda (" + compiti.size() + "):");
        if (compiti.isEmpty()) {
            System.out.println("  nessun compito");
        }
        for (Compito c : compiti) {
            System.out.println("  " + c);
        }
    }
}
