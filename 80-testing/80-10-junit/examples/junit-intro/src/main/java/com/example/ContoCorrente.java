package com.example;

public class ContoCorrente {

    private double saldo;

    public ContoCorrente() {
        this.saldo = 0;
    }

    public double getSaldo() {
        return saldo;
    }

    public void deposita(double importo) {
        if (importo <= 0) {
            throw new IllegalArgumentException("L'importo deve essere positivo");
        }
        saldo += importo;
    }

    public void preleva(double importo) {
        if (importo <= 0) {
            throw new IllegalArgumentException("L'importo deve essere positivo");
        }
        if (importo > saldo) {
            throw new IllegalArgumentException("Saldo insufficiente");
        }
        saldo -= importo;
    }
}
