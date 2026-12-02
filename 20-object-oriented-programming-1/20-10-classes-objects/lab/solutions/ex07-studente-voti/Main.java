// Esercizio 7 · Studente e voti
// Obiettivo: un oggetto che contiene un array, gestito con un contatore
public class Main {
    public static void main(String[] args) {
        StudenteVoti anna = new StudenteVoti("Anna", 5);
        anna.aggiungiVoto(28);
        anna.aggiungiVoto(30);
        anna.aggiungiVoto(25);
        anna.aggiungiVoto(27);

        StudenteVoti marco = new StudenteVoti("Marco", 5);
        marco.aggiungiVoto(22);
        marco.aggiungiVoto(31);
        marco.aggiungiVoto(24);
        marco.aggiungiVoto(19);
        marco.aggiungiVoto(26);

        StudenteVoti luca = new StudenteVoti("Luca", 2);
        luca.aggiungiVoto(30);
        luca.aggiungiVoto(29);
        luca.aggiungiVoto(18);

        StudenteVoti[] studenti = {anna, marco, luca};
        for (StudenteVoti s : studenti) {
            System.out.println(s + " (max " + s.getVotoMassimo() + ", min " + s.getVotoMinimo() + ")");
        }

        // Ricerca del massimo, come con gli array di numeri: si parte dal primo
        StudenteVoti migliore = studenti[0];
        for (int i = 1; i < studenti.length; i++) {
            if (studenti[i].calcolaMedia() > migliore.calcolaMedia()) {
                migliore = studenti[i];
            }
        }
        System.out.println("Media più alta: " + migliore.getNome());
    }
}
