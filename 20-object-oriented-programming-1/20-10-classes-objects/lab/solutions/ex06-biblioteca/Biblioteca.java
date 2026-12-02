public class Biblioteca {

    private Libro[] libri;
    private int numLibri;

    // L'array nasce con tutte le celle a null: numLibri dice quante sono occupate
    public Biblioteca(int capienza) {
        this.libri = new Libro[capienza];
        this.numLibri = 0;
    }

    public boolean aggiungi(Libro libro) {
        if (numLibri < libri.length) {
            libri[numLibri] = libro;
            numLibri++;
            return true;
        }
        System.out.println("Biblioteca piena: " + libro.getTitolo() + " non aggiunto");
        return false;
    }

    // Si scorrono solo le celle occupate; le stringhe si confrontano con equals
    public Libro cercaPerTitolo(String titolo) {
        for (int i = 0; i < numLibri; i++) {
            if (libri[i].getTitolo().equals(titolo)) {
                return libri[i];
            }
        }
        return null;
    }

    public void stampaDisponibili() {
        for (int i = 0; i < numLibri; i++) {
            if (libri[i].isDisponibile()) {
                System.out.println(libri[i]);
            }
        }
    }
}
