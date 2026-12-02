// Esercizio 5 · Feed di un social
public class PostVideo extends Post {
    private String titolo;
    private int durataSecondi;

    public PostVideo(String autore, String titolo, int durataSecondi) {
        super(autore);
        this.titolo = titolo;
        this.durataSecondi = durataSecondi;
    }

    public int getDurataSecondi() {
        return durataSecondi;
    }

    @Override
    public String anteprima() {
        return getAutore() + " pubblica il video \"" + titolo + "\"";
    }
}
