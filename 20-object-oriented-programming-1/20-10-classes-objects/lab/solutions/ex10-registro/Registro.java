public class Registro {

    private StudenteVoti[] studenti;
    private int numStudenti;

    public Registro(int capienza) {
        this.studenti = new StudenteVoti[capienza];
        this.numStudenti = 0;
    }

    public boolean iscrivi(StudenteVoti studente) {
        if (numStudenti < studenti.length) {
            studenti[numStudenti] = studente;
            numStudenti++;
            return true;
        }
        System.out.println("Registro pieno: " + studente.getNome() + " non iscritto");
        return false;
    }

    public StudenteVoti cercaPerNome(String nome) {
        for (int i = 0; i < numStudenti; i++) {
            if (studenti[i].getNome().equals(nome)) {
                return studenti[i];
            }
        }
        return null;
    }

    public double getMediaClasse() {
        if (numStudenti == 0) {
            return 0;
        }
        double somma = 0;
        for (int i = 0; i < numStudenti; i++) {
            somma += studenti[i].calcolaMedia();
        }
        return somma / numStudenti;
    }

    // Con il registro vuoto non c'è un migliore: si restituisce null
    public StudenteVoti getMigliore() {
        if (numStudenti == 0) {
            return null;
        }
        StudenteVoti migliore = studenti[0];
        for (int i = 1; i < numStudenti; i++) {
            if (studenti[i].calcolaMedia() > migliore.calcolaMedia()) {
                migliore = studenti[i];
            }
        }
        return migliore;
    }

    public void stampaPagella() {
        for (int i = 0; i < numStudenti; i++) {
            System.out.println(studenti[i].getNome() + ": " + studenti[i].calcolaMedia());
        }
    }
}
