public abstract class Animale {
    private String nome;

    public Animale(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    // Ogni animale ha il suo verso: qui c'è solo la firma
    public abstract String verso();

    // Metodo concreto: chiama verso(), che a runtime è quello della sottoclasse
    public void presenta() {
        System.out.println("Sono " + nome + " e faccio: " + verso());
    }
}
