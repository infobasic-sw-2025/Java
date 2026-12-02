// Esercizio 12 · Playlist musicale
// Obiettivo: aggiungere, cercare e rimuovere oggetti in un array gestito da una classe
public class Main {
    public static void main(String[] args) {
        Playlist playlist = new Playlist("Viaggio", 10);
        playlist.aggiungi(new Canzone("Azzurro", "Adriano Celentano", 222));
        playlist.aggiungi(new Canzone("Volare", "Domenico Modugno", 213));
        playlist.aggiungi(new Canzone("Il cielo in una stanza", "Gino Paoli", 167));
        playlist.aggiungi(new Canzone("Cielo e terra", "Luca Carboni", 245));
        playlist.aggiungi(new Canzone("La canzone del sole", "Lucio Battisti", 340));

        System.out.println(playlist);
        playlist.stampa();

        System.out.println();
        System.out.println("Titoli che contengono \"cielo\":");
        Canzone[] risultati = playlist.cerca("cielo");
        for (Canzone c : risultati) {
            System.out.println("  " + c);
        }

        System.out.println();
        System.out.println("Rimozione di Volare: " + playlist.rimuovi("Volare"));
        System.out.println("Rimozione di Yesterday: " + playlist.rimuovi("Yesterday"));
        playlist.stampa();
        System.out.println("Durata totale: " + playlist.getDurataTotale() + " s, cioè " + playlist.getDurataTotaleFormattata());
        System.out.println(playlist);
    }
}
