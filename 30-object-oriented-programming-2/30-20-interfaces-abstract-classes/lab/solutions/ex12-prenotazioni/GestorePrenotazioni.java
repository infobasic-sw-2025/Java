public class GestorePrenotazioni {
    // Ogni prenotazione occupa almeno un posto: bastano array grandi quanto i posti
    private Prenotazione[] interno;
    private Prenotazione[] esterno;
    private int quanteInterno;
    private int quanteEsterno;
    private int liberiInterno;
    private int liberiEsterno;

    public GestorePrenotazioni(int postiInterno, int postiEsterno) {
        interno = new Prenotazione[postiInterno];
        esterno = new Prenotazione[postiEsterno];
        liberiInterno = postiInterno;
        liberiEsterno = postiEsterno;
    }

    public boolean prenota(Prenotazione p) {
        // Prima scelta: interno, salvo preferenza diversa di una singola
        String prima = Sala.INTERNO;
        if (p instanceof PrenotazioneSingola s && s.getPreferenza().equals(Sala.ESTERNO)) {
            prima = Sala.ESTERNO;
        }

        if (prima.equals(Sala.INTERNO)) {
            return mettiInterno(p) || mettiEsterno(p);
        }
        return mettiEsterno(p) || mettiInterno(p);
    }

    private boolean mettiInterno(Prenotazione p) {
        if (p.getNumeroPosti() > liberiInterno) {
            return false;
        }
        interno[quanteInterno] = p;
        quanteInterno++;
        liberiInterno -= p.getNumeroPosti();
        return true;
    }

    private boolean mettiEsterno(Prenotazione p) {
        if (p.getNumeroPosti() > liberiEsterno) {
            return false;
        }
        esterno[quanteEsterno] = p;
        quanteEsterno++;
        liberiEsterno -= p.getNumeroPosti();
        return true;
    }

    public boolean terminaPrenotazione(Prenotazione p) {
        int pos = cerca(interno, quanteInterno, p);
        if (pos != -1) {
            togli(interno, quanteInterno, pos);
            quanteInterno--;
            liberiInterno += p.getNumeroPosti();
            return true;
        }
        pos = cerca(esterno, quanteEsterno, p);
        if (pos != -1) {
            togli(esterno, quanteEsterno, pos);
            quanteEsterno--;
            liberiEsterno += p.getNumeroPosti();
            return true;
        }
        return false;
    }

    private int cerca(Prenotazione[] sala, int quante, Prenotazione p) {
        for (int i = 0; i < quante; i++) {
            if (sala[i] == p) {
                return i;
            }
        }
        return -1;
    }

    // Sposta indietro di una posizione gli elementi dopo pos
    private void togli(Prenotazione[] sala, int quante, int pos) {
        for (int i = pos; i < quante - 1; i++) {
            sala[i] = sala[i + 1];
        }
        sala[quante - 1] = null;
    }

    public Prenotazione[] prenotazioniInterno() {
        return copia(interno, quanteInterno);
    }

    public Prenotazione[] prenotazioniEsterno() {
        return copia(esterno, quanteEsterno);
    }

    // Array della misura giusta, senza null in fondo
    private Prenotazione[] copia(Prenotazione[] sala, int quante) {
        Prenotazione[] risultato = new Prenotazione[quante];
        for (int i = 0; i < quante; i++) {
            risultato[i] = sala[i];
        }
        return risultato;
    }

    public int getLiberiInterno() {
        return liberiInterno;
    }

    public int getLiberiEsterno() {
        return liberiEsterno;
    }
}
