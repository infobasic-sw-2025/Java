// Esercizio 6 · Biblioteca
// Obiettivo: una classe che gestisce un array di oggetti di un'altra classe
public class Main {
    public static void main(String[] args) {
        Biblioteca biblioteca = new Biblioteca(10);
        biblioteca.aggiungi(new Libro("I promessi sposi", "Alessandro Manzoni"));
        biblioteca.aggiungi(new Libro("Il nome della rosa", "Umberto Eco"));
        biblioteca.aggiungi(new Libro("Se questo è un uomo", "Primo Levi"));
        biblioteca.aggiungi(new Libro("Il barone rampante", "Italo Calvino"));
        biblioteca.aggiungi(new Libro("La coscienza di Zeno", "Italo Svevo"));

        // cercaPerTitolo restituisce lo stesso oggetto che sta nell'array
        Libro libro = biblioteca.cercaPerTitolo("Il nome della rosa");
        System.out.println("Prestito di " + libro.getTitolo() + ": " + libro.presta());
        libro = biblioteca.cercaPerTitolo("Il barone rampante");
        System.out.println("Prestito di " + libro.getTitolo() + ": " + libro.presta());
        System.out.println("Secondo prestito di " + libro.getTitolo() + ": " + libro.presta());

        // Un titolo che non c'è: il risultato è null e va controllato prima di usarlo
        libro = biblioteca.cercaPerTitolo("Il Gattopardo");
        if (libro == null) {
            System.out.println("Il Gattopardo non è in biblioteca");
        }

        System.out.println();
        System.out.println("Libri disponibili:");
        biblioteca.stampaDisponibili();
    }
}
