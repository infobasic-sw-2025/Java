public class Dado {

    private int facce;
    private int ultimoLancio;

    public Dado(int facce) {
        this.facce = facce;
    }

    // Math.random() dà un double in [0, 1): moltiplicato per facce e troncato va da 0 a facce - 1
    public int lancia() {
        ultimoLancio = (int) (Math.random() * facce) + 1;
        return ultimoLancio;
    }

    public int getUltimoLancio() {
        return ultimoLancio;
    }

    public String toString() {
        return "Dado[facce=" + facce + ", ultimo=" + ultimoLancio + "]";
    }
}
