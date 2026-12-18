public class Studente {

    private static final int ETA_MASSIMA = 130;
    private static final double MEDIA_MASSIMA = 30.0;
    private static final double MEDIA_SUFFICIENTE = 18.0;

    private String nome;
    private int eta;
    private double media;

    public Studente(String nome, int eta) {
        this(nome, eta, 0.0);
    }

    public Studente(String nome, int eta, double media) {
        setNome(nome);
        setEta(eta);
        setMedia(media);
    }

    public String getNome() {
        return nome;
    }

    public int getEta() {
        return eta;
    }

    public double getMedia() {
        return media;
    }

    public final void setNome(String nome) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("Il nome è obbligatorio");
        }
        this.nome = nome;
    }

    public final void setEta(int eta) {
        if (eta < 0 || eta > ETA_MASSIMA) {
            throw new IllegalArgumentException("Età non valida: " + eta);
        }
        this.eta = eta;
    }

    public final void setMedia(double media) {
        if (media < 0 || media > MEDIA_MASSIMA) {
            throw new IllegalArgumentException("Media non valida: " + media);
        }
        this.media = media;
    }

    public boolean isSufficiente() {
        return media >= MEDIA_SUFFICIENTE;
    }

    @Override
    public String toString() {
        return "Studente{nome=" + nome + ", eta=" + eta + ", media=" + media + "}";
    }
}
