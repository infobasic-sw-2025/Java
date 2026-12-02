public class PrenotazioneSingola extends Prenotazione {
    private String preferenza;

    public PrenotazioneSingola(String codice, String preferenza) {
        super(codice);
        this.preferenza = preferenza;
    }

    public String getPreferenza() {
        return preferenza;
    }

    @Override
    public int getNumeroPosti() {
        return 1;
    }
}
