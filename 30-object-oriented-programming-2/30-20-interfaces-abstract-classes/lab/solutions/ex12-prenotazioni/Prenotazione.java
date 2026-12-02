public abstract class Prenotazione {
    private String codice;

    public Prenotazione(String codice) {
        this.codice = codice;
    }

    public String getCodice() {
        return codice;
    }

    public abstract int getNumeroPosti();

    @Override
    public String toString() {
        return codice + ", posti: " + getNumeroPosti();
    }
}
