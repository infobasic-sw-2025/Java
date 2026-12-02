// Esercizio 5 · Feed di un social
public abstract class Post {
    private String autore;

    public Post(String autore) {
        this.autore = autore;
    }

    public String getAutore() {
        return autore;
    }

    public abstract String anteprima();
}
