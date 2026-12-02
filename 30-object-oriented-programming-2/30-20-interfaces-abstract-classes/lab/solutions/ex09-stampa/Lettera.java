public class Lettera extends Documento {
    private String destinatario;

    public Lettera(String titolo, String autore, String destinatario) {
        super(titolo, autore);
        this.destinatario = destinatario;
    }

    @Override
    public void stampa() {
        System.out.println("Lettera: " + intestazione() + ", per " + destinatario);
    }
}
