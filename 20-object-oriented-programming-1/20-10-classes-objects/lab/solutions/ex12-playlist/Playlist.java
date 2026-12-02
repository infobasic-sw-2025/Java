public class Playlist {

    private String nome;
    private Canzone[] canzoni;
    private int numCanzoni;

    public Playlist(String nome, int capienza) {
        this.nome = nome;
        this.canzoni = new Canzone[capienza];
        this.numCanzoni = 0;
    }

    public boolean aggiungi(Canzone canzone) {
        if (numCanzoni < canzoni.length) {
            canzoni[numCanzoni] = canzone;
            numCanzoni++;
            return true;
        }
        System.out.println("Playlist piena: " + canzone.getTitolo() + " non aggiunta");
        return false;
    }

    // Le canzoni dopo quella rimossa scalano di una posizione: non restano buchi
    public boolean rimuovi(String titolo) {
        for (int i = 0; i < numCanzoni; i++) {
            if (canzoni[i].getTitolo().equals(titolo)) {
                for (int j = i; j < numCanzoni - 1; j++) {
                    canzoni[j] = canzoni[j + 1];
                }
                canzoni[numCanzoni - 1] = null;
                numCanzoni--;
                return true;
            }
        }
        return false;
    }

    public int getDurataTotale() {
        int totale = 0;
        for (int i = 0; i < numCanzoni; i++) {
            totale += canzoni[i].getDurataSecondi();
        }
        return totale;
    }

    public String getDurataTotaleFormattata() {
        int totale = getDurataTotale();
        return (totale / 60) + "m " + (totale % 60) + "s";
    }

    // Due passaggi: prima si contano i risultati per creare l'array della dimensione giusta, poi si riempie
    public Canzone[] cerca(String parola) {
        int trovate = 0;
        for (int i = 0; i < numCanzoni; i++) {
            if (canzoni[i].getTitolo().contains(parola)) {
                trovate++;
            }
        }
        Canzone[] risultato = new Canzone[trovate];
        int k = 0;
        for (int i = 0; i < numCanzoni; i++) {
            if (canzoni[i].getTitolo().contains(parola)) {
                risultato[k] = canzoni[i];
                k++;
            }
        }
        return risultato;
    }

    public void stampa() {
        for (int i = 0; i < numCanzoni; i++) {
            System.out.println((i + 1) + ". " + canzoni[i]);
        }
    }

    public String toString() {
        return "Playlist " + nome + ": " + numCanzoni + " canzoni, " + getDurataTotaleFormattata();
    }
}
