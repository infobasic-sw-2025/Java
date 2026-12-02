// Esercizio 4 · Dispositivi: cosa si perde con l'upcasting
public class Stampante extends Dispositivo {

    public Stampante(String nome) {
        super(nome);
    }

    public void stampa(String documento) {
        System.out.println(getNome() + " stampa " + documento);
    }
}
