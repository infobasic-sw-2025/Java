// La classe astratta implementa l'interfaccia ma lascia stampa() alle sottoclassi
public abstract class Documento implements Stampabile {
    private String titolo;
    private String autore;

    public Documento(String titolo, String autore) {
        this.titolo = titolo;
        this.autore = autore;
    }

    public String intestazione() {
        return titolo + " di " + autore;
    }
}
