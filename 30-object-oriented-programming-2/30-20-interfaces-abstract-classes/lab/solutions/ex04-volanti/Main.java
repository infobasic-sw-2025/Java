public class Main {
    public static void main(String[] args) {
        // Il tipo della variabile è l'interfaccia
        Volante v = new Drone("DR-01");
        v.vola();
        v.atterra();

        System.out.println("---");
        Volante[] flotta = { new Aereo("ITA"), new Uccello("passero"), new Drone("DR-02") };
        faiVolare(flotta);
    }

    // Funziona con qualsiasi classe che implementa Volante
    public static void faiVolare(Volante[] flotta) {
        for (Volante v : flotta) {
            v.vola();
            v.atterra();
        }
    }
}
