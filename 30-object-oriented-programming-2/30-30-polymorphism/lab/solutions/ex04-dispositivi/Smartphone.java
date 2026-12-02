// Esercizio 4 · Dispositivi: cosa si perde con l'upcasting
public class Smartphone extends Dispositivo implements Ricaricabile {

    public Smartphone(String nome) {
        super(nome);
    }

    // Metodo che esiste solo in Smartphone
    public void scattaFoto() {
        System.out.println(getNome() + " scatta una foto");
    }

    @Override
    public void ricarica() {
        System.out.println(getNome() + " in carica con USB-C");
    }
}
