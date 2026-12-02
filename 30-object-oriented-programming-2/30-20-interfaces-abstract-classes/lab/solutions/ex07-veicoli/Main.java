public class Main {
    public static void main(String[] args) {
        Veicolo[] parco = {
            new Auto("AB123CD", 200),
            new Moto("EF456GH", 150),
            new AutoElettrica("IL789MN", 300, 60)
        };

        int elettrici = 0;
        for (Veicolo v : parco) {
            System.out.println(v.getTarga() + ": " + v.consumo() + " L/100km, "
                    + v.litriConsumati() + " litri consumati");
            // instanceof funziona anche con le interfacce
            if (v instanceof Elettrico e) {
                System.out.println("  elettrico, autonomia " + e.autonomia() + " km");
                elettrici++;
            }
        }
        System.out.println("Veicoli elettrici: " + elettrici);
    }
}
