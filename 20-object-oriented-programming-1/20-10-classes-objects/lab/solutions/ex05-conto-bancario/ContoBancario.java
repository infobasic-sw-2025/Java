public class ContoBancario {

    private String intestatario;
    private String numeroConto;
    private double saldo;

    public ContoBancario(String intestatario, String numeroConto) {
        this.intestatario = intestatario;
        this.numeroConto = numeroConto;
        this.saldo = 0;
    }

    public void versa(double importo) {
        if (importo > 0) {
            saldo += importo;
        } else {
            System.out.println("Versamento non valido: " + importo);
        }
    }

    public boolean preleva(double importo) {
        if (importo > 0 && importo <= saldo) {
            saldo -= importo;
            return true;
        }
        return false;
    }

    public String getIntestatario() {
        return intestatario;
    }

    public String getNumeroConto() {
        return numeroConto;
    }

    // Nessun setSaldo: il saldo cambia solo con versa e preleva
    public double getSaldo() {
        return saldo;
    }

    public String toString() {
        return "Conto " + numeroConto + " di " + intestatario + " — saldo: " + saldo + " EUR";
    }
}
