// Implementazione multipla: una fattura si stampa e si invia
public class Fattura implements Stampabile, Inviabile {
    private int numero;
    private double importo;

    public Fattura(int numero, double importo) {
        this.numero = numero;
        this.importo = importo;
    }

    @Override
    public void stampa() {
        System.out.println("Stampa fattura n. " + numero + " - " + importo + " EUR");
    }

    @Override
    public void invia(String destinatario) {
        System.out.println("Fattura n. " + numero + " inviata a " + destinatario);
    }
}
