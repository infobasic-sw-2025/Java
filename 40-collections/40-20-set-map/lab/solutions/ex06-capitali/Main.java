// Esercizio 6 · Capitali
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;
import java.util.TreeSet;

public class Main {
    public static void main(String[] args) {
        // Map.of: mappa fissa, le chiavi sono in minuscolo
        Map<String, String> capitali = Map.of(
                "italia", "Roma",
                "francia", "Parigi",
                "spagna", "Madrid",
                "germania", "Berlino",
                "portogallo", "Lisbona",
                "grecia", "Atene",
                "austria", "Vienna");

        Scanner in = new Scanner(System.in);
        Set<String> trovate = new TreeSet<>();
        Set<String> sconosciute = new LinkedHashSet<>();

        System.out.print("Nazione (fine per terminare): ");
        String nazione = in.nextLine().trim();
        while (!nazione.equalsIgnoreCase("fine")) {
            String chiave = nazione.toLowerCase();
            if (nazione.isEmpty()) {
                System.out.println("Nazione vuota, riprova");
            } else if (capitali.containsKey(chiave)) {
                System.out.println("La capitale di " + nazione + " è " + capitali.get(chiave));
                trovate.add(chiave);
            } else {
                System.out.println("Non conosco " + nazione);
                sconosciute.add(nazione);
            }
            System.out.print("Nazione (fine per terminare): ");
            nazione = in.nextLine().trim();
        }
        in.close();

        System.out.println("Trovate (" + trovate.size() + "): " + trovate);
        System.out.println("Sconosciute: " + sconosciute);

        // Le chiavi della mappa, in ordine, che non sono state cercate
        Set<String> nonCercate = new TreeSet<>();
        for (String n : capitali.keySet()) {
            if (!trovate.contains(n)) {
                nonCercate.add(n);
            }
        }
        System.out.println("Non cercate: " + nonCercate);
    }
}
