public class Uccello implements Volante {
    private String specie;

    public Uccello(String specie) {
        this.specie = specie;
    }

    @Override
    public void vola() {
        System.out.println("Il " + specie + " sbatte le ali");
    }

    @Override
    public void atterra() {
        System.out.println("Il " + specie + " si posa su un ramo");
    }
}
