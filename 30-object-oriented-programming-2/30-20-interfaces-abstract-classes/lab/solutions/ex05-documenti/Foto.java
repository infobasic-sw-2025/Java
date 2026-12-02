public class Foto implements Stampabile {
    private String nomeFile;

    public Foto(String nomeFile) {
        this.nomeFile = nomeFile;
    }

    @Override
    public void stampa() {
        System.out.println("Stampa foto " + nomeFile);
    }
}
