public class Main {

    public static void main(String[] args) {
        mostraStudenti();
        mostraConti();
        mostraClasse();
    }

    private static void mostraStudenti() {
        System.out.println("=== STUDENTE ===");
        Studente anna = new Studente("Anna", 20, 27.5);
        Studente marco = new Studente("Marco", 22);
        marco.setMedia(24.0);
        System.out.println(anna);
        System.out.println(marco);
        System.out.println(anna.getNome() + " sufficiente? " + anna.isSufficiente());

        try {
            marco.setEta(-5);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
        try {
            marco.setMedia(35);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
        System.out.println();
    }

    private static void mostraConti() {
        System.out.println("=== CONTO CORRENTE ===");
        ContoCorrente contoAnna = new ContoCorrente("Anna", 1000);
        ContoCorrente contoMarco = new ContoCorrente("Marco", 500);
        System.out.println(contoAnna);

        contoAnna.versa(500);
        System.out.println(contoAnna);

        contoAnna.preleva(200);
        System.out.println(contoAnna);

        try {
            contoAnna.preleva(5000);
        } catch (IllegalStateException e) {
            System.out.println(e.getMessage());
        }

        contoAnna.versa(100);
        System.out.println(contoAnna);
        System.out.println(contoMarco);
        System.out.println();
    }

    private static void mostraClasse() {
        System.out.println("=== ARRAY DI STUDENTI ===");
        Studente[] classe = {
                new Studente("Anna", 20, 27.5),
                new Studente("Marco", 22, 24.0),
                new Studente("Luca", 19, 28.0),
                new Studente("Sara", 21, 19.5)
        };
        for (Studente studente : classe) {
            System.out.println(studente);
        }
        System.out.println();

        Studente migliore = trovaMigliore(classe);
        System.out.println("Miglior media: " + migliore.getNome() + " con " + migliore.getMedia());
        System.out.println("Studenti sufficienti: " + contaSufficienti(classe) + "/" + classe.length);
    }

    private static Studente trovaMigliore(Studente[] studenti) {
        Studente migliore = studenti[0];
        for (Studente studente : studenti) {
            if (studente.getMedia() > migliore.getMedia()) {
                migliore = studente;
            }
        }
        return migliore;
    }

    private static int contaSufficienti(Studente[] studenti) {
        int sufficienti = 0;
        for (Studente studente : studenti) {
            if (studente.isSufficiente()) {
                sufficienti++;
            }
        }
        return sufficienti;
    }
}
