package com.example;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class CalcolatriceTest {

    Calcolatrice calc = new Calcolatrice();

    @Test
    void sommaDueNumeri() {
        assertEquals(5, calc.somma(2, 3));
    }

    @Test
    void divisionePerZero() {
        assertThrows(ArithmeticException.class, () -> calc.dividi(4, 0));
    }
}
