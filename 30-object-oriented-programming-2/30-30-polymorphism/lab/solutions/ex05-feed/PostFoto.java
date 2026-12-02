// Esercizio 5 · Feed di un social
public class PostFoto extends Post {
    private String file;
    private int miPiace;

    public PostFoto(String autore, String file, int miPiace) {
        super(autore);
        this.file = file;
        this.miPiace = miPiace;
    }

    public int getMiPiace() {
        return miPiace;
    }

    @Override
    public String anteprima() {
        return getAutore() + " pubblica la foto " + file + " (" + miPiace + " mi piace)";
    }
}
