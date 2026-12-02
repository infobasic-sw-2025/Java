// Esercizio 12 · Torneo di calcetto
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;

public class Torneo {
    private List<String> risultati = new ArrayList<>();   // in ordine, anche ripetuti
    private Set<String> squadre = new TreeSet<>();        // ognuna una volta, in ordine alfabetico
    private Map<String, Integer> punti = new HashMap<>(); // squadra -> punti
    private Set<String> sconfitte = new HashSet<>();      // squadre che hanno perso almeno una volta

    public void registra(String casa, int golCasa, String ospite, int golOspite) {
        risultati.add(casa + " " + golCasa + "-" + golOspite + " " + ospite);
        squadre.add(casa);
        squadre.add(ospite);
        if (golCasa > golOspite) {
            aggiungiPunti(casa, 3);
            aggiungiPunti(ospite, 0);
            sconfitte.add(ospite);
        } else if (golCasa < golOspite) {
            aggiungiPunti(casa, 0);
            aggiungiPunti(ospite, 3);
            sconfitte.add(casa);
        } else {
            aggiungiPunti(casa, 1);
            aggiungiPunti(ospite, 1);
        }
    }

    private void aggiungiPunti(String squadra, int p) {
        punti.put(squadra, punti.getOrDefault(squadra, 0) + p);
    }

    public int puntiDi(String squadra) {
        return punti.getOrDefault(squadra, 0);
    }

    public void stampaRisultati() {
        for (int i = 0; i < risultati.size(); i++) {
            System.out.println("  " + (i + 1) + ". " + risultati.get(i));
        }
    }

    // Dal punteggio più alto; a parità di punti in ordine alfabetico
    public void stampaClassifica() {
        TreeSet<Integer> valori = new TreeSet<>(punti.values());
        int posizione = 1;
        for (int p : valori.reversed()) {
            for (String s : squadre) {
                if (punti.get(s) == p) {
                    System.out.println(String.format("  %d. %-7s %d punti", posizione, s, p));
                    posizione++;
                }
            }
        }
    }

    public List<String> capolista() {
        TreeSet<Integer> valori = new TreeSet<>(punti.values());
        int massimo = valori.getLast();
        List<String> risultato = new ArrayList<>();
        for (String s : squadre) {
            if (punti.get(s) == massimo) {
                risultato.add(s);
            }
        }
        return risultato;
    }

    public Set<String> imbattute() {
        Set<String> risultato = new TreeSet<>();
        for (String s : squadre) {
            if (!sconfitte.contains(s)) {
                risultato.add(s);
            }
        }
        return risultato;
    }

    public Set<String> getSquadre() {
        return squadre;
    }
}
