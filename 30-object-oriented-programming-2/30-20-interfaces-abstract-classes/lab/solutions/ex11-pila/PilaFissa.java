// Composizione: la pila HA un array, non È un array
public class PilaFissa implements Pila {
    private String[] elementi;
    private int quanti;

    public PilaFissa(int capienza) {
        elementi = new String[capienza];
        quanti = 0;
    }

    @Override
    public boolean push(String elemento) {
        if (quanti == elementi.length) {
            return false;
        }
        elementi[quanti] = elemento;
        quanti++;
        return true;
    }

    @Override
    public String pop() {
        if (quanti == 0) {
            return null;
        }
        quanti--;
        String cima = elementi[quanti];
        elementi[quanti] = null;
        return cima;
    }

    @Override
    public boolean vuota() {
        return quanti == 0;
    }

    @Override
    public int dimensione() {
        return quanti;
    }
}
