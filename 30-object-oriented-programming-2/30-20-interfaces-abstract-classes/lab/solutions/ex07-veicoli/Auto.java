public class Auto extends Veicolo {

    public Auto(String targa, int kmPercorsi) {
        super(targa, kmPercorsi);
    }

    @Override
    public double consumo() {
        return 6.5;
    }
}
