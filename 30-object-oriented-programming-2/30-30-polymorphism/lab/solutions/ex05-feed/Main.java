// Esercizio 5 · Feed di un social
public class Main {
    public static void main(String[] args) {
        Post[] feed = {
            new PostTesto("anna", "Domani verifica di Java!"),
            new PostFoto("marco", "tramonto.jpg", 120),
            new PostVideo("giulia", "Tutorial Git", 754),
            new PostTesto("luca", "Qualcuno ha gli appunti sul polimorfismo?"),
            new PostFoto("anna", "classe.jpg", 45),
            new PostVideo("marco", "Gol di sabato", 38)
        };

        for (Post p : feed) {
            System.out.println(p.anteprima());
        }
        System.out.println("---");

        int foto = 0;
        int miPiace = 0;
        int secondiVideo = 0;
        PostTesto piuLungo = null;
        for (Post p : feed) {
            if (p instanceof PostFoto f) {
                foto++;
                miPiace += f.getMiPiace();
            } else if (p instanceof PostVideo v) {
                secondiVideo += v.getDurataSecondi();
            } else if (p instanceof PostTesto t) {
                if (piuLungo == null || t.getTesto().length() > piuLungo.getTesto().length()) {
                    piuLungo = t;
                }
            }
        }

        System.out.println("Foto: " + foto + ", mi piace in totale: " + miPiace);
        System.out.println(String.format("Durata dei video: %d:%02d", secondiVideo / 60, secondiVideo % 60));
        System.out.println("Testo più lungo: " + piuLungo.getAutore()
                + " (" + piuLungo.getTesto().length() + " caratteri)");
    }
}
