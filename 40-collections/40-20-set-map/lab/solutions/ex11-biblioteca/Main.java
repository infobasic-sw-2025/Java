// Esercizio 11 · Biblioteca di classe
public class Main {
    public static void main(String[] args) {
        Biblioteca b = new Biblioteca();
        b.aggiungi(new Libro("L01", "Il barone rampante", "Calvino"));
        b.aggiungi(new Libro("L02", "Le città invisibili", "Calvino"));
        b.aggiungi(new Libro("L03", "La coscienza di Zeno", "Svevo"));
        b.aggiungi(new Libro("L04", "Il fu Mattia Pascal", "Pirandello"));
        b.aggiungi(new Libro("L05", "Uno, nessuno e centomila", "Pirandello"));
        System.out.println("Aggiunto di nuovo L03? " + b.aggiungi(new Libro("L03", "La coscienza di Zeno", "Svevo")));
        System.out.println("Primo arrivato: " + b.primoArrivato() + ", ultimo: " + b.ultimoArrivato());
        System.out.println("Autori: " + b.autori());
        System.out.println("---");

        System.out.println(b.presta("L01", "Anna"));
        System.out.println(b.presta("L04", "Anna"));
        System.out.println(b.presta("L03", "Luca"));
        System.out.println(b.presta("L01", "Marco"));
        System.out.println(b.presta("L09", "Marco"));
        System.out.println("Disponibili: " + b.disponibili());
        System.out.println("Libri di Anna: " + b.libriDi("Anna"));
        System.out.println("Restituito L01? " + b.restituisci("L01"));
        System.out.println("Restituito L01 di nuovo? " + b.restituisci("L01"));
        System.out.println("Libri di Anna: " + b.libriDi("Anna"));
        System.out.println("Disponibili: " + b.disponibili());
        System.out.println("---");

        System.out.println("Proposta Bassani: " + b.proponi(new Libro("L06", "Il giardino dei Finzi-Contini", "Bassani")));
        System.out.println("Proposta Bassani di nuovo: " + b.proponi(new Libro("L06", "Il giardino dei Finzi-Contini", "Bassani")));
        System.out.println("Proposta Morante: " + b.proponi(new Libro("L07", "L'isola di Arturo", "Morante")));
        System.out.println("Proposta Calvino: " + b.proponi(new Libro("L02", "Le città invisibili", "Calvino")));
        System.out.println("Proposte: " + b.getProposte());
    }
}
