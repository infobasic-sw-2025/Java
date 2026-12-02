// Esercizio 8 · Il parcheggio
public class Main {
    public static void main(String[] args) {
        Parcheggio p = new Parcheggio(3);
        String[] arrivi = {"AA111AA", "BB222BB", "CC333CC", "DD444DD"};
        String inAttesa = null;

        for (int i = 0; i < arrivi.length; i++) {
            try {
                p.entra(arrivi[i]);
            } catch (ParcheggioPienoException e) {
                System.out.println("Attesa: " + e.getMessage());
                inAttesa = e.getTarga();
            }
        }
        System.out.println("Posti liberi: " + p.postiLiberi());

        p.esci("BB222BB");
        try {
            p.entra(inAttesa);
        } catch (ParcheggioPienoException e) {
            System.out.println("Attesa: " + e.getMessage());
        }

        try {
            p.esci("ZZ999ZZ");
        } catch (IllegalArgumentException e) {
            System.out.println("Errore: " + e.getMessage());
        }
    }
}
