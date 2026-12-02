// Esercizio 12 · Torneo di calcetto
public class Main {
    public static void main(String[] args) {
        Torneo t = new Torneo();
        t.registra("Leoni", 2, "Tigri", 1);
        t.registra("Aquile", 0, "Orsi", 0);
        t.registra("Tigri", 3, "Orsi", 0);
        t.registra("Leoni", 1, "Aquile", 1);
        t.registra("Orsi", 2, "Leoni", 1);
        t.registra("Aquile", 2, "Tigri", 0);

        System.out.println("Risultati:");
        t.stampaRisultati();
        System.out.println("Squadre: " + t.getSquadre());
        System.out.println("Classifica:");
        t.stampaClassifica();
        System.out.println("Capolista: " + t.capolista());
        System.out.println("Imbattute: " + t.imbattute());
        System.out.println("Punti dei Leoni: " + t.puntiDi("Leoni"));
        System.out.println("Punti dei Lupi: " + t.puntiDi("Lupi"));
    }
}
