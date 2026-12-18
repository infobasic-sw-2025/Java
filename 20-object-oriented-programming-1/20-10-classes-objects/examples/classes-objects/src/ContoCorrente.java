public class ContoCorrente {

    private final String titolare;
    private double saldo;

    public ContoCorrente(String titolare, double saldoIniziale) {
        if (titolare == null || titolare.isBlank()) {
            throw new IllegalArgumentException("Il titolare è obbligatorio");
        }
        if (saldoIniziale < 0) {
            throw new IllegalArgumentException("Il saldo iniziale non può essere negativo: " + saldoIniziale);
        }
        this.titolare = titolare;
        this.saldo = saldoIniziale;
    }

    public String getTitolare() {
        return titolare;
    }

    public double getSaldo() {
        return saldo;
    }

    public void versa(double importo) {
        verificaImporto(importo);
        saldo += importo;
    }

    public void preleva(double importo) {
        verificaImporto(importo);
        if (importo > saldo) {
            throw new IllegalStateException("Saldo insufficiente: richiesti " + importo + ", disponibili " + saldo);
        }
        saldo -= importo;
    }

    private void verificaImporto(double importo) {
        if (importo <= 0) {
            throw new IllegalArgumentException("L'importo deve essere positivo: " + importo);
        }
    }

    @Override
    public String toString() {
        return titolare + " · saldo " + saldo + " EUR";
    }
}
