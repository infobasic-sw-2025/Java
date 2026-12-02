// Esercizio 4 · Dispositivi: cosa si perde con l'upcasting
public class Main {
    public static void main(String[] args) {
        // Upcasting automatico: uno Smartphone è un Dispositivo
        Dispositivo d = new Smartphone("Pixel");
        d.accendi();
        // d.scattaFoto(); // non compila: il compilatore vede solo Dispositivo

        // Downcasting esplicito: qui è sicuro perché l'oggetto è davvero uno Smartphone
        Smartphone s = (Smartphone) d;
        s.scattaFoto();
        System.out.println("---");

        Dispositivo[] scrivania = {
            new Smartphone("Pixel"),
            new Stampante("Epson"),
            new Cuffie("AirPods")
        };

        // instanceof con la classe, la superclasse e l'interfaccia
        for (Dispositivo x : scrivania) {
            System.out.println(x.getNome()
                    + ": Dispositivo " + (x instanceof Dispositivo)
                    + ", Smartphone " + (x instanceof Smartphone)
                    + ", Stampante " + (x instanceof Stampante)
                    + ", Ricaricabile " + (x instanceof Ricaricabile));
        }
        System.out.println("---");

        // Pattern matching: controllo del tipo e variabile già pronta
        for (Dispositivo x : scrivania) {
            x.accendi();
            if (x instanceof Smartphone tel) {
                tel.scattaFoto();
            }
            if (x instanceof Stampante st) {
                st.stampa("orario.pdf");
            }
            if (x instanceof Ricaricabile r) {
                r.ricarica();
            }
        }
    }
}
