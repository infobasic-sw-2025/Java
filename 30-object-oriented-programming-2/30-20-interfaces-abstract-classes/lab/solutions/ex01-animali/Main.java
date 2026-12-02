public class Main {
    public static void main(String[] args) {
        // Animale a = new Animale("Boh"); // non compila: Animale è astratta

        Animale[] animali = { new Cane("Rex"), new Gatto("Tom"), new Cane("Fido") };
        for (Animale a : animali) {
            a.presenta();
        }
    }
}
