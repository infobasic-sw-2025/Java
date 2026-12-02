// Esercizio 12 · Agenda dei compiti
import java.util.List;

public class Main {
    public static void main(String[] args) {
        AgendaCompiti agenda = new AgendaCompiti();
        agenda.aggiungi(new Compito("Matematica", "esercizi pag. 52", 2));
        agenda.aggiungi(new Compito("Storia", "riassunto cap. 4", 5));
        agenda.aggiungi(new Compito("Informatica", "lab sulle liste", 1));
        agenda.aggiungi(new Compito("Matematica", "ripasso equazioni", 6));
        agenda.aggiungi(new Compito("Inglese", "tema sulle vacanze", 3));
        agenda.stampa();
        System.out.println("---");

        String[] fatti = { "lab sulle liste", "riassunto cap. 4", "ricerca di scienze" };
        for (String descrizione : fatti) {
            if (!agenda.segnaFatto(descrizione)) {
                System.out.println("Non trovato: " + descrizione);
            }
        }
        agenda.stampa();
        System.out.println("---");

        List<Compito> daFare = agenda.daFare();
        System.out.println("Da fare: " + daFare.size());
        System.out.println("Matematica:");
        for (Compito c : agenda.perMateria("Matematica")) {
            System.out.println("  " + c);
        }
        System.out.println("Più urgente: " + agenda.piuUrgente().getDescrizione());
        System.out.println("---");

        System.out.println("Tolti i compiti fatti: " + agenda.rimuoviFatti());
        agenda.stampa();
    }
}
