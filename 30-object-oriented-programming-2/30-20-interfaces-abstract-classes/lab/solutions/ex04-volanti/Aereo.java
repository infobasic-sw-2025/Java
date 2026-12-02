public class Aereo implements Volante {
    private String compagnia;

    public Aereo(String compagnia) {
        this.compagnia = compagnia;
    }

    // public è obbligatorio: nell'interfaccia il metodo è public
    @Override
    public void vola() {
        System.out.println("L'aereo " + compagnia + " decolla dalla pista");
    }

    @Override
    public void atterra() {
        System.out.println("L'aereo " + compagnia + " atterra in aeroporto");
    }
}
