// Esercizio 8 · Il parcheggio
public class Parcheggio {
    private String[] posti; // null = posto libero

    public Parcheggio(int numeroPosti) {
        posti = new String[numeroPosti];
    }

    public int postiLiberi() {
        int liberi = 0;
        for (int i = 0; i < posti.length; i++) {
            if (posti[i] == null) {
                liberi++;
            }
        }
        return liberi;
    }

    public void entra(String targa) throws ParcheggioPienoException {
        if (targa == null || targa.isBlank()) {
            throw new IllegalArgumentException("Targa mancante");
        }
        for (int i = 0; i < posti.length; i++) {
            if (posti[i] == null) {
                posti[i] = targa;
                System.out.println(targa + " entra al posto " + (i + 1));
                return;
            }
        }
        throw new ParcheggioPienoException(targa);
    }

    // Unchecked: far uscire un'auto che non c'è è un errore di chi chiama
    public void esci(String targa) {
        for (int i = 0; i < posti.length; i++) {
            if (targa.equals(posti[i])) {
                posti[i] = null;
                System.out.println(targa + " esce dal posto " + (i + 1));
                return;
            }
        }
        throw new IllegalArgumentException("Auto non presente: " + targa);
    }
}
