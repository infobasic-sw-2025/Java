// Esercizio 7 · Via la catena di instanceof
public class Main {
    public static void main(String[] args) {
        Personaggio[] squadra = {
            new Guerriero("Brakka", 12),
            new Mago("Elandra", 30),
            new Arciere("Tirion", 3),
            new Ladro("Vex")
        };

        int numero = 1;
        for (Personaggio p : squadra) {
            System.out.print("Turno " + numero + ". ");
            turno(p);
            numero++;
        }
    }

    // Prima era una catena di instanceof; ora è una riga e non cambia più
    public static void turno(Personaggio p) {
        System.out.println(p.azione());
    }
}
