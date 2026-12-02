// Esercizio 4 · Dispositivi: cosa si perde con l'upcasting
public class Dispositivo {
    private String nome;

    public Dispositivo(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    public void accendi() {
        System.out.println(nome + " si accende");
    }
}
