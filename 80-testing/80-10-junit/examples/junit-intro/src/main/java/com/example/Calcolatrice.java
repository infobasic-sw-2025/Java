package com.example;

public class Calcolatrice {

    public int somma(int a, int b) {
        return a + b;
    }

    public int sottrazione(int a, int b) {
        return a - b;
    }

    public int moltiplicazione(int a, int b) {
        return a * b;
    }

    public int divisione(int a, int b) {
        if (b == 0) {
            throw new ArithmeticException("Divisione per zero");
        }
        return a / b;
    }

    public boolean isPari(int n) {
        return n % 2 == 0;
    }
}
