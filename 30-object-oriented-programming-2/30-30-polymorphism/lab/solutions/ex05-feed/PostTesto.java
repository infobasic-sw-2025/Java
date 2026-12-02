// Esercizio 5 · Feed di un social
public class PostTesto extends Post {
    private String testo;

    public PostTesto(String autore, String testo) {
        super(autore);
        this.testo = testo;
    }

    public String getTesto() {
        return testo;
    }

    @Override
    public String anteprima() {
        return getAutore() + " scrive: " + testo;
    }
}
