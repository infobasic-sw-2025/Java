// Esercizio 3 · Lista degli invitati
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        List<String> invitati = new ArrayList<>();

        System.out.print("Nome (fine per terminare): ");
        String nome = in.nextLine().trim();
        while (!nome.equalsIgnoreCase("fine")) {
            if (nome.isEmpty()) {
                System.out.println("Nome vuoto, riprova");
            } else if (invitati.contains(nome)) {
                System.out.println(nome + " è già in lista");
            } else {
                invitati.add(nome);
            }
            System.out.print("Nome (fine per terminare): ");
            nome = in.nextLine().trim();
        }

        if (invitati.isEmpty()) {
            System.out.println("Nessun invitato");
        } else {
            System.out.println("Invitati (" + invitati.size() + "): " + invitati);
            System.out.print("Chi non viene? ");
            String assente = in.nextLine().trim();
            // remove(Object) dice se l'elemento c'era
            if (invitati.remove(assente)) {
                System.out.println(assente + " tolto: " + invitati);
            } else {
                System.out.println(assente + " non era in lista");
            }
        }
        in.close();
    }
}
