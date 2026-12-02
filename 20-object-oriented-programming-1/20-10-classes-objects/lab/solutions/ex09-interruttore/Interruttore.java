public class Interruttore {

    // Non una copia della lampadina: un riferimento all'oggetto creato nel main
    private Lampadina lampadina;

    public Interruttore(Lampadina lampadina) {
        this.lampadina = lampadina;
    }

    public void premi() {
        lampadina.aziona();
    }
}
