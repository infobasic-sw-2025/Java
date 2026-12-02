public class Messaggio implements Inviabile {
    private String testo;

    public Messaggio(String testo) {
        this.testo = testo;
    }

    @Override
    public void invia(String destinatario) {
        System.out.println("Messaggio \"" + testo + "\" inviato a " + destinatario);
    }
}
