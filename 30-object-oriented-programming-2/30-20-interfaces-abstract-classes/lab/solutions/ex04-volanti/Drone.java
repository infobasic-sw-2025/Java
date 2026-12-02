public class Drone implements Volante {
    private String codice;

    public Drone(String codice) {
        this.codice = codice;
    }

    @Override
    public void vola() {
        System.out.println("Il drone " + codice + " accende le eliche");
    }

    @Override
    public void atterra() {
        System.out.println("Il drone " + codice + " scende in verticale");
    }
}
