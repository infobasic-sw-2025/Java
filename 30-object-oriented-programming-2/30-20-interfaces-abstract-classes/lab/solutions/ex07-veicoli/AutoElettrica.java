// extends prima, implements dopo
public class AutoElettrica extends Veicolo implements Elettrico {
    private int batteriaKWh;

    public AutoElettrica(String targa, int kmPercorsi, int batteriaKWh) {
        super(targa, kmPercorsi);
        this.batteriaKWh = batteriaKWh;
    }

    @Override
    public double consumo() {
        return 0;
    }

    @Override
    public int autonomia() {
        // 6 km per ogni kWh di carica
        return batteriaKWh * 6;
    }
}
