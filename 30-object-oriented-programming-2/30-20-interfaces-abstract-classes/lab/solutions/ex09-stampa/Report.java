public class Report extends Documento {
    private int pagine;

    public Report(String titolo, String autore, int pagine) {
        super(titolo, autore);
        this.pagine = pagine;
    }

    @Override
    public void stampa() {
        System.out.println("Report: " + intestazione() + ", " + pagine + " pagine");
    }
}
