public class Cronometro {

    private long tempoInizio;
    private long tempoFine;
    private boolean inCorso;

    // System.currentTimeMillis() restituisce i millisecondi trascorsi dal 1° gennaio 1970
    public void avvia() {
        tempoInizio = System.currentTimeMillis();
        inCorso = true;
    }

    public void ferma() {
        tempoFine = System.currentTimeMillis();
        inCorso = false;
    }

    // Se il cronometro sta ancora andando, la durata arriva fino a adesso
    public long getDurataMillis() {
        if (inCorso) {
            return System.currentTimeMillis() - tempoInizio;
        }
        return tempoFine - tempoInizio;
    }

    // 1000.0 rende la divisione decimale
    public double getDurataSecondi() {
        return getDurataMillis() / 1000.0;
    }

    public String toString() {
        return "Durata: " + getDurataMillis() + " ms (" + getDurataSecondi() + " s)";
    }
}
