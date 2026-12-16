package model;

import java.time.LocalDate;

/**
 * Rappresenta un'abitazione pubblicata da un host.
 * Contiene informazioni su caratteristiche, prezzo e periodo di disponibilità.
 */
public class Abitazione {
    private Long id;
    private String nome;
    private String indirizzo;
    private int numeroLocali;
    private int postiLetto;
    private int piano;
    private double prezzoPerNotte;
    private LocalDate dataInizioDisponibilita;
    private LocalDate dataFineDisponibilita;
    private String codiceHost; // riferimento all'host proprietario

    public Abitazione() {}

    public Abitazione(Long id, String nome, String indirizzo, int numeroLocali,
                      int postiLetto, int piano, double prezzoPerNotte,
                      LocalDate dataInizioDisponibilita, LocalDate dataFineDisponibilita,
                      String codiceHost) {
        this.id = id;
        this.nome = nome;
        this.indirizzo = indirizzo;
        this.numeroLocali = numeroLocali;
        this.postiLetto = postiLetto;
        this.piano = piano;
        this.prezzoPerNotte = prezzoPerNotte;
        this.dataInizioDisponibilita = dataInizioDisponibilita;
        this.dataFineDisponibilita = dataFineDisponibilita;
        this.codiceHost = codiceHost;
    }

    // Getters e Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getIndirizzo() {
        return indirizzo;
    }

    public void setIndirizzo(String indirizzo) {
        this.indirizzo = indirizzo;
    }

    public int getNumeroLocali() {
        return numeroLocali;
    }

    public void setNumeroLocali(int numeroLocali) {
        this.numeroLocali = numeroLocali;
    }

    public int getPostiLetto() {
        return postiLetto;
    }

    public void setPostiLetto(int postiLetto) {
        this.postiLetto = postiLetto;
    }

    public int getPiano() {
        return piano;
    }

    public void setPiano(int piano) {
        this.piano = piano;
    }

    public double getPrezzoPerNotte() {
        return prezzoPerNotte;
    }

    public void setPrezzoPerNotte(double prezzoPerNotte) {
        this.prezzoPerNotte = prezzoPerNotte;
    }

    public LocalDate getDataInizioDisponibilita() {
        return dataInizioDisponibilita;
    }

    public void setDataInizioDisponibilita(LocalDate dataInizioDisponibilita) {
        this.dataInizioDisponibilita = dataInizioDisponibilita;
    }

    public LocalDate getDataFineDisponibilita() {
        return dataFineDisponibilita;
    }

    public void setDataFineDisponibilita(LocalDate dataFineDisponibilita) {
        this.dataFineDisponibilita = dataFineDisponibilita;
    }

    public String getCodiceHost() {
        return codiceHost;
    }

    public void setCodiceHost(String codiceHost) {
        this.codiceHost = codiceHost;
    }

    @Override
    public String toString() {
        return "Abitazione{id=" + id + ", nome='" + nome + "', postiLetto=" + postiLetto + "}";
    }
}
