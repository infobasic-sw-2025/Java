public class Main {
    public static void main(String[] args) {
        Figura[] figure = { new Quadrato(4), new Rettangolo(6, 5), new Triangolo(10, 3) };
        for (Figura f : figure) {
            f.stampaArea();
        }

        Figura max = trovaMassima(figure);
        System.out.println("Area massima: " + max.nome() + " (" + max.area() + ")");
    }

    public static Figura trovaMassima(Figura[] figure) {
        Figura max = figure[0];
        for (int i = 1; i < figure.length; i++) {
            if (figure[i].area() > max.area()) {
                max = figure[i];
            }
        }
        return max;
    }
}
