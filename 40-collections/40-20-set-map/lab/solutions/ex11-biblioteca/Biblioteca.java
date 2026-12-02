// Esercizio 11 · Biblioteca di classe
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;

public class Biblioteca {
    // codice -> libro; LinkedHashMap per avere firstEntry e lastEntry
    private LinkedHashMap<String, Libro> catalogo = new LinkedHashMap<>();
    // codice -> nome di chi ha il libro
    private Map<String, String> prestiti = new LinkedHashMap<>();
    // libri da comprare, senza doppioni
    private Set<Libro> proposte = new LinkedHashSet<>();

    public boolean aggiungi(Libro l) {
        if (catalogo.containsKey(l.getCodice())) {
            return false;
        }
        catalogo.put(l.getCodice(), l);
        return true;
    }

    public String presta(String codice, String studente) {
        Libro l = catalogo.get(codice);
        if (l == null) {
            return codice + ": non in catalogo";
        }
        if (prestiti.containsKey(codice)) {
            return l.getTitolo() + ": già in prestito a " + prestiti.get(codice);
        }
        prestiti.put(codice, studente);
        return l.getTitolo() + ": prestato a " + studente;
    }

    public boolean restituisci(String codice) {
        return prestiti.remove(codice) != null;
    }

    public List<Libro> disponibili() {
        List<Libro> risultato = new ArrayList<>();
        for (Libro l : catalogo.values()) {
            if (!prestiti.containsKey(l.getCodice())) {
                risultato.add(l);
            }
        }
        return risultato;
    }

    public List<Libro> libriDi(String studente) {
        List<Libro> risultato = new ArrayList<>();
        for (Map.Entry<String, String> e : prestiti.entrySet()) {
            if (e.getValue().equals(studente)) {
                risultato.add(catalogo.get(e.getKey()));
            }
        }
        return risultato;
    }

    public Set<String> autori() {
        Set<String> risultato = new TreeSet<>();
        for (Libro l : catalogo.values()) {
            risultato.add(l.getAutore());
        }
        return risultato;
    }

    // add usa equals e hashCode di Libro: lo stesso codice non entra due volte
    public boolean proponi(Libro l) {
        if (catalogo.containsKey(l.getCodice())) {
            return false;
        }
        return proposte.add(l);
    }

    public Set<Libro> getProposte() {
        return proposte;
    }

    public Libro primoArrivato() {
        return catalogo.firstEntry().getValue();
    }

    public Libro ultimoArrivato() {
        return catalogo.lastEntry().getValue();
    }
}
