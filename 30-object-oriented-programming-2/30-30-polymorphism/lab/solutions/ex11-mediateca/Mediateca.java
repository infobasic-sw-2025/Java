// Esercizio 11 · Mediateca della scuola
public class Mediateca {
    private Articolo[] catalogo;
    private int quanti;

    public Mediateca(int capienza) {
        catalogo = new Articolo[capienza];
    }

    public boolean aggiungi(Articolo a) {
        if (quanti == catalogo.length) {
            return false;
        }
        catalogo[quanti] = a;
        quanti++;
        return true;
    }

    public Articolo trova(String codice) {
        for (int i = 0; i < quanti; i++) {
            if (catalogo[i].getCodice().equals(codice)) {
                return catalogo[i];
            }
        }
        return null;
    }

    // Polimorfismo: toString() chiama la descrizione() di ogni sottoclasse
    public void stampaCatalogo() {
        for (int i = 0; i < quanti; i++) {
            System.out.println("  " + catalogo[i]);
        }
    }

    // Solo i libri hanno un autore: serve instanceof
    public void cercaAutore(String autore) {
        System.out.println("Libri di " + autore + ":");
        for (int i = 0; i < quanti; i++) {
            if (catalogo[i] instanceof Libro l && l.getAutore().equals(autore)) {
                System.out.println("  " + l.getTitolo());
            }
        }
    }

    public void riepilogo() {
        int libri = 0;
        int riviste = 0;
        int film = 0;
        for (int i = 0; i < quanti; i++) {
            // switch come istruzione: anche qui la gerarchia sealed evita il default
            switch (catalogo[i]) {
                case Libro l -> libri++;
                case Rivista r -> riviste++;
                case Film f -> film++;
            }
        }
        System.out.println("Libri: " + libri + ", riviste: " + riviste + ", film: " + film);
    }

    public static int giorniPrestito(Articolo a) {
        return switch (a) {
            case Libro l -> 30;
            case Rivista r -> 7;
            case Film f -> 3;
        };
    }

    public static double penale(Articolo a, int giorniTenuto) {
        int ritardo = giorniTenuto - giorniPrestito(a);
        if (ritardo <= 0) {
            return 0;
        }
        double tariffa = switch (a) {
            case Libro l -> 0.20;
            case Rivista r -> 0.10;
            case Film f -> 1.00;
        };
        return ritardo * tariffa;
    }
}
