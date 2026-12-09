package com.example;

public class Saluto {

    private String nome;
    private String messaggio;

    public Saluto(String nome, String messaggio) {
        this.nome = nome;
        this.messaggio = messaggio;
    }

    public String getNome() {
        return nome;
    }

    public String getMessaggio() {
        return messaggio;
    }

    @Override
    public String toString() {
        return "Saluto{nome='" + nome + "', messaggio='" + messaggio + "'}";
    }
}
