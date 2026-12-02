public class StudenteVoti {

    private String nome;
    private int[] voti;
    private int numVoti;

    public StudenteVoti(String nome, int maxVoti) {
        this.nome = nome;
        this.voti = new int[maxVoti];
        this.numVoti = 0;
    }

    public String getNome() {
        return nome;
    }

    public boolean aggiungiVoto(int voto) {
        if (voto < 18 || voto > 30) {
            System.out.println("Voto non valido per " + nome + ": " + voto);
            return false;
        }
        if (numVoti == voti.length) {
            System.out.println("Spazio esaurito per " + nome + ": voto " + voto + " non aggiunto");
            return false;
        }
        voti[numVoti] = voto;
        numVoti++;
        return true;
    }

    // Senza voti la media vale 0, invece di dividere per zero
    public double calcolaMedia() {
        if (numVoti == 0) {
            return 0;
        }
        int somma = 0;
        for (int i = 0; i < numVoti; i++) {
            somma += voti[i];
        }
        return (double) somma / numVoti;
    }

    // Massimo e minimo partono dal primo voto, non da 0; senza voti restituiscono 0
    public int getVotoMassimo() {
        if (numVoti == 0) {
            return 0;
        }
        int max = voti[0];
        for (int i = 1; i < numVoti; i++) {
            if (voti[i] > max) {
                max = voti[i];
            }
        }
        return max;
    }

    public int getVotoMinimo() {
        if (numVoti == 0) {
            return 0;
        }
        int min = voti[0];
        for (int i = 1; i < numVoti; i++) {
            if (voti[i] < min) {
                min = voti[i];
            }
        }
        return min;
    }

    public String toString() {
        return nome + " — voti: " + numVoti + ", media: " + calcolaMedia();
    }
}
