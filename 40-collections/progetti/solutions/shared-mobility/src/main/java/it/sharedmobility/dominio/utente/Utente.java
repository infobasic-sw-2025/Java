package it.sharedmobility.dominio.utente;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

public class Utente {

    private final int id;
    private final String nome;
    private final String cognome;
    private final LocalDate dataDiNascita;
    private final String codiceFiscale;
    private final Set<String> patenti;
    private boolean haCasco;
    private int creditoCentesimi;

    public Utente(int id, String nome, String cognome, LocalDate dataDiNascita,
                  String codiceFiscale, Set<String> patenti, boolean haCasco) {
        if (id <= 0) {
            throw new IllegalArgumentException("L'id deve essere positivo");
        }
        if (dataDiNascita == null || dataDiNascita.isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("Data di nascita non valida");
        }
        if (codiceFiscale == null || codiceFiscale.length() != 16) {
            throw new IllegalArgumentException("Il codice fiscale deve avere 16 caratteri");
        }
        this.id = id;
        this.nome = obbligatorio(nome, "nome");
        this.cognome = obbligatorio(cognome, "cognome");
        this.dataDiNascita = dataDiNascita;
        this.codiceFiscale = codiceFiscale.toUpperCase();
        this.patenti = new HashSet<>();
        for (String categoria : patenti) {
            this.patenti.add(validaCategoria(categoria));
        }
        this.haCasco = haCasco;
    }

    private static String obbligatorio(String valore, String campo) {
        if (valore == null || valore.isBlank()) {
            throw new IllegalArgumentException("Il campo " + campo + " è obbligatorio");
        }
        return valore.strip();
    }

    private static String validaCategoria(String categoria) {
        if (!CategoriaPatente.isValida(categoria)) {
            throw new IllegalArgumentException("Categoria di patente sconosciuta: " + categoria);
        }
        return categoria;
    }

    public void aggiungiPatente(String categoria) {
        patenti.add(validaCategoria(categoria));
    }

    public boolean haPatente(String categoria) {
        return patenti.contains(categoria);
    }

    public boolean haCasco() {
        return haCasco;
    }

    public void setHaCasco(boolean haCasco) {
        this.haCasco = haCasco;
    }

    public void ricaricaCredito(int centesimi) {
        if (centesimi <= 0) {
            throw new IllegalArgumentException("La ricarica deve essere positiva");
        }
        creditoCentesimi += centesimi;
    }

    public void addebita(int centesimi) {
        if (centesimi < 0) {
            throw new IllegalArgumentException("L'addebito non può essere negativo");
        }
        creditoCentesimi -= centesimi;
    }

    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getCognome() {
        return cognome;
    }

    public LocalDate getDataDiNascita() {
        return dataDiNascita;
    }

    public String getCodiceFiscale() {
        return codiceFiscale;
    }

    public Set<String> getPatenti() {
        return new HashSet<>(patenti);
    }

    public int getCreditoCentesimi() {
        return creditoCentesimi;
    }

    @Override
    public boolean equals(Object altro) {
        if (this == altro) {
            return true;
        }
        if (!(altro instanceof Utente utente)) {
            return false;
        }
        return id == utente.id;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(id);
    }

    @Override
    public String toString() {
        return nome + " " + cognome + " (#" + id + ")";
    }
}
