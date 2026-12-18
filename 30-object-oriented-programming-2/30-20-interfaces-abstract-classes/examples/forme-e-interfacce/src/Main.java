public class Main {

    public static void main(String[] args) {
        Forma[] forme = { new Cerchio("rosso", 5), new Rettangolo("blu", 4, 3) };
        for (Forma forma : forme) {
            System.out.println(forma.descrizione());
        }

        Volante[] flotta = { new Aereo(), new Anatra() };
        for (Volante volante : flotta) {
            volante.vola();
        }

        Anatra paperella = new Anatra();
        paperella.vola();
        paperella.nuota();
    }
}
