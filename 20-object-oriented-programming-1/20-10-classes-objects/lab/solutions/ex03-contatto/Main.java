// Esercizio 3 · Contatto
// Obiettivo: un array di oggetti, riempito cella per cella con new
public class Main {
    public static void main(String[] args) {
        Contatto[] rubrica = new Contatto[5];
        rubrica[0] = new Contatto("Anna", "Rossi", "333 1234567");
        rubrica[1] = new Contatto("Marco", "Bianchi", "347 7654321");
        rubrica[2] = new Contatto("Luca", "Verdi", "320 1112233");
        rubrica[3] = new Contatto("Sara", "Neri", "339 4445566");
        rubrica[4] = new Contatto("Giulia", "Esposito", "348 9998877");

        // Il setter modifica l'oggetto che sta nell'array
        rubrica[2].setTelefono("320 0000000");

        System.out.println("Rubrica:");
        for (Contatto c : rubrica) {
            System.out.println(c);
        }
    }
}
