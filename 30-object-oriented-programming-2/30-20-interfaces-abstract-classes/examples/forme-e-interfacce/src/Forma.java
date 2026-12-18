public abstract class Forma {

    private final String colore;

    protected Forma(String colore) {
        if (colore == null || colore.isBlank()) {
            throw new IllegalArgumentException("Il colore è obbligatorio");
        }
        this.colore = colore;
    }

    public abstract double area();

    public String getColore() {
        return colore;
    }

    public String descrizione() {
        return String.format("Forma di colore %s, area = %.2f", colore, area());
    }
}
