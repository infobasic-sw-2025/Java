public class Moto extends Veicolo {

    public Moto(String targa, int kmPercorsi) {
        super(targa, kmPercorsi);
    }

    @Override
    public double consumo() {
        return 4.0;
    }
}
