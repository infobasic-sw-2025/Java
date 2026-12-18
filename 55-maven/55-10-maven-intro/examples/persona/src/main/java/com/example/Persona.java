package com.example;

public class Persona {

    private static final int ETA_MAGGIORE_ETA = 18;

    private String nome;
    private String cognome;
    private int eta;

    public Persona() {
    }

    public Persona(String nome, String cognome, int eta) {
        setNome(nome);
        setCognome(cognome);
        setEta(eta);
    }

    public String getNome() {
        return nome;
    }

    public final void setNome(String nome) {
        this.nome = obbligatorio(nome, "nome");
    }

    public String getCognome() {
        return cognome;
    }

    public final void setCognome(String cognome) {
        this.cognome = obbligatorio(cognome, "cognome");
    }

    public int getEta() {
        return eta;
    }

    public final void setEta(int eta) {
        if (eta < 0) {
            throw new IllegalArgumentException("L'età non può essere negativa: " + eta);
        }
        this.eta = eta;
    }

    public String getNomeCompleto() {
        return nome + " " + cognome;
    }

    public boolean isMaggiorenne() {
        return eta >= ETA_MAGGIORE_ETA;
    }

    private static String obbligatorio(String valore, String campo) {
        if (valore == null || valore.isBlank()) {
            throw new IllegalArgumentException("Il campo " + campo + " è obbligatorio");
        }
        return valore;
    }

    @Override
    public String toString() {
        return "Persona{nome='" + nome + "', cognome='" + cognome + "', eta=" + eta + "}";
    }
}
