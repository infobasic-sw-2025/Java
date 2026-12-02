import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        Studente[] classe = {
            new Studente("Marco", 7),
            new Studente("Anna", 9),
            new Studente("Luca", 6),
            new Studente("Giulia", 9),
            new Studente("Paolo", 7)
        };

        Studente anna = classe[1];
        Studente luca = classe[2];
        System.out.println("anna.compareTo(luca) < 0? " + (anna.compareTo(luca) < 0));

        // Arrays.sort usa compareTo: funziona perché Studente è Comparable
        Arrays.sort(classe);
        for (int i = 0; i < classe.length; i++) {
            System.out.println((i + 1) + ". " + classe[i]);
        }
    }
}
