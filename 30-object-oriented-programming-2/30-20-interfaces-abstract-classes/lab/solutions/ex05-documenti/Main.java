public class Main {
    public static void main(String[] args) {
        Fattura fattura = new Fattura(42, 150.0);

        // Lo stesso oggetto finisce in due array di tipo diverso
        Stampabile[] daStampare = { fattura, new Foto("vacanze.jpg") };
        Inviabile[] daInviare = { fattura, new Messaggio("Ci vediamo alle 9") };

        stampaTutti(daStampare);
        System.out.println("---");
        inviaTutti(daInviare, "anna@email.it");
    }

    public static void stampaTutti(Stampabile[] elenco) {
        for (Stampabile s : elenco) {
            s.stampa();
        }
    }

    public static void inviaTutti(Inviabile[] elenco, String destinatario) {
        for (Inviabile i : elenco) {
            i.invia(destinatario);
        }
    }
}
