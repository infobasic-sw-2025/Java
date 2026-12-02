public class PilaEstendibile implements Pila {
    private String[] elementi;
    private int quanti;

    public PilaEstendibile(int capienzaIniziale) {
        elementi = new String[capienzaIniziale];
        quanti = 0;
    }

    @Override
    public boolean push(String elemento) {
        if (quanti == elementi.length) {
            // Array pieno: se ne crea uno grande il doppio e si copiano gli elementi
            String[] piuGrande = new String[elementi.length * 2];
            for (int i = 0; i < quanti; i++) {
                piuGrande[i] = elementi[i];
            }
            elementi = piuGrande;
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
