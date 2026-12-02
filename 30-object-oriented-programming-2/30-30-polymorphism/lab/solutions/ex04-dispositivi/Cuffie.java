// Esercizio 4 · Dispositivi: cosa si perde con l'upcasting
public class Cuffie extends Dispositivo implements Ricaricabile {

    public Cuffie(String nome) {
        super(nome);
    }

    @Override
    public void ricarica() {
        System.out.println(getNome() + " in carica nella custodia");
    }
}
