// Esercizio 6 · Trova l'errore (versioni corrette dei frammenti)
public class Main {
    public static void main(String[] args) {
        // Frammento 1: riporta() si chiama dopo il controllo del tipo
        Animale a1 = new Cane("Rex");
        if (a1 instanceof Cane c) {
            c.riporta();
        }

        // Frammento 2: si controlla il tipo prima del cast
        Animale a2 = new Gatto("Tom");
        if (a2 instanceof Cane c) {
            c.riporta();
        } else {
            System.out.println(a2.getNome() + " non è un cane");
        }

        // Frammento 3: un Gatto si assegna a un Gatto o a un Animale
        Animale a3 = new Gatto("Tom");
        System.out.println(a3.verso());

        // Frammento 4: con il tipo Animale il controllo ha senso
        Animale rex = new Cane("Rex");
        System.out.println(rex instanceof Gatto);

        // Frammento 5: vedi Gatto.java
        Animale a5 = new Gatto("Luna");
        System.out.println(a5.verso());

        // Frammento 6: c si usa solo dentro l'if
        Animale a6 = new Cane("Fido");
        if (a6 instanceof Cane c) {
            c.riporta();
        }

        // Frammento 7: non era un errore
        Animale a7 = null;
        System.out.println(a7 instanceof Cane);
    }
}
