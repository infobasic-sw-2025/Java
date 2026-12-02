// Esercizio 12 · Agenda dei compiti
public class Compito {
    private String materia;
    private String descrizione;
    private int giorni; // giorni alla consegna
    private boolean fatto;

    public Compito(String materia, String descrizione, int giorni) {
        this.materia = materia;
        this.descrizione = descrizione;
        this.giorni = giorni;
    }

    public String getMateria() {
        return materia;
    }

    public String getDescrizione() {
        return descrizione;
    }

    public int getGiorni() {
        return giorni;
    }

    public boolean isFatto() {
        return fatto;
    }

    public void segnaFatto() {
        fatto = true;
    }

    @Override
    public String toString() {
        String quando = giorni == 1 ? "per domani" : "tra " + giorni + " giorni";
        return String.format("[%s] %-12s %-22s %s", fatto ? "x" : " ", materia, descrizione, quando);
    }
}
