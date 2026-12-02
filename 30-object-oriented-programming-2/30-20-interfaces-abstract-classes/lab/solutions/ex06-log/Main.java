public class Main {
    public static void main(String[] args) {
        Loggabile[] eventi = {
            new Utente("Anna", "anna@email.it"),
            new Ordine("A12", 49.9),
            new Errore("pagamento rifiutato")
        };

        Loggabile.logTutti(eventi);
        System.out.println("Prefisso usato: \"" + Loggabile.PREFISSO + "\"");
    }
}
