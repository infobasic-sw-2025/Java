// Esercizio 12 · Il centro padel
// Checked: un campo già prenotato è un caso normale, chi prenota deve prevederlo
public class CampoOccupatoException extends Exception {

    public CampoOccupatoException(int campo, int ora, String giocatore) {
        super("Il campo " + campo + " alle " + ora + " è già prenotato da " + giocatore);
    }
}
