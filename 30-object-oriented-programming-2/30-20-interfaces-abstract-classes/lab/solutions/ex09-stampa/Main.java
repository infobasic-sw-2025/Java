public class Main {
    public static void main(String[] args) {
        Stampabile[] coda = {
            new Report("Vendite 2026", "Anna", 12),
            new Etichetta("FRAGILE"),
            new Lettera("Convocazione", "Marco", "Laura")
        };

        stampaElenco(coda);

        int documenti = 0;
        for (Stampabile s : coda) {
            if (s instanceof Documento) {
                documenti++;
            }
        }
        System.out.println("Documenti in coda: " + documenti + " su " + coda.length);
    }

    public static void stampaElenco(Stampabile[] elenco) {
        for (Stampabile s : elenco) {
            s.stampa();
            System.out.println("---");
        }
    }
}
