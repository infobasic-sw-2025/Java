// Esercizio 8 · Cronometro
// Obiettivo: un oggetto senza costruttore esplicito, che usa quello di default
public class Main {
    public static void main(String[] args) {
        Cronometro cronometro = new Cronometro();

        cronometro.avvia();
        long somma = 0;
        for (int i = 0; i < 500000000; i++) {
            somma += i % 7;
        }
        cronometro.ferma();

        // Si stampa la somma, così il ciclo produce un risultato che viene usato
        System.out.println("Somma calcolata: " + somma);
        System.out.println(cronometro);
        System.out.println("Millisecondi: " + cronometro.getDurataMillis());
        System.out.println("Secondi: " + cronometro.getDurataSecondi());
    }
}
