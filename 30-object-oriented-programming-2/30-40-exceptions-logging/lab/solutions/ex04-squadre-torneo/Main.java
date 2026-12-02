// Esercizio 4 · Squadre per il torneo
public class Main {

    // Parte 1: un catch per ogni eccezione e il finally
    static void conDueCatch(int iscritti, String[] proposte) {
        for (int i = 0; i < proposte.length; i++) {
            try {
                int perSquadra = Integer.parseInt(proposte[i]);
                int squadre = iscritti / perSquadra;
                int fuori = iscritti % perSquadra;
                System.out.println("Squadre da " + perSquadra + ": " + squadre + " squadre, " + fuori + " iscritti restano fuori");
            } catch (NumberFormatException e) {
                System.out.println("Non è un numero: " + proposte[i]);
            } catch (ArithmeticException e) {
                System.out.println("Una squadra non può avere 0 giocatori");
            } finally {
                System.out.println("-- proposta " + (i + 1) + " valutata");
            }
        }
    }

    // Parte 2: le due eccezioni gestite allo stesso modo, con il multi-catch
    static void conMultiCatch(int iscritti, String[] proposte) {
        for (int i = 0; i < proposte.length; i++) {
            try {
                int perSquadra = Integer.parseInt(proposte[i]);
                System.out.println("Squadre da " + perSquadra + ": " + (iscritti / perSquadra) + " squadre");
            } catch (NumberFormatException | ArithmeticException e) {
                System.out.println("Proposta scartata: " + e.getMessage());
            }
        }
    }

    public static void main(String[] args) {
        int iscritti = 22;
        String[] proposte = {"5", "sei", "0", "11"};

        conDueCatch(iscritti, proposte);
        System.out.println("---");
        conMultiCatch(iscritti, proposte);
    }
}
