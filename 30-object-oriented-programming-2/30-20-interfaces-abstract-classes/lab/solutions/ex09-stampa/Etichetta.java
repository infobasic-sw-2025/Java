// Non è un Documento, ma sa stamparsi: implementa direttamente l'interfaccia
public class Etichetta implements Stampabile {
    private String testo;

    public Etichetta(String testo) {
        this.testo = testo;
    }

    @Override
    public void stampa() {
        System.out.println("Etichetta: [" + testo + "]");
    }
}
