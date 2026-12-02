public class Canzone {

    private String titolo;
    private String artista;
    private int durataSecondi;

    public Canzone(String titolo, String artista, int durataSecondi) {
        this.titolo = titolo;
        this.artista = artista;
        this.durataSecondi = durataSecondi;
    }

    public String getTitolo() {
        return titolo;
    }

    public String getArtista() {
        return artista;
    }

    public int getDurataSecondi() {
        return durataSecondi;
    }

    public String toString() {
        return titolo + " — " + artista + " (" + durataSecondi + " s)";
    }
}
