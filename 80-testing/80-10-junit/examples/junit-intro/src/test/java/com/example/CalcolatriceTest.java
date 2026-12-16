package com.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class CalcolatriceTest {

    private Calcolatrice calc;

    @BeforeEach
    void setUp() {
        calc = new Calcolatrice();
    }

    @Test
    @DisplayName("3 + 4 fa 7")
    void sommaDuePositivi() {
        assertEquals(7, calc.somma(3, 4));
    }

    @Test
    @DisplayName("La divisione per zero lancia un'eccezione")
    void divisionePerZero() {
        assertThrows(ArithmeticException.class, () -> calc.divisione(10, 0));
    }

    @ParameterizedTest
    @CsvSource({
        "3, 4, 7",
        "5, 0, 5",
        "-3, -4, -7"
    })
    void somma(int a, int b, int atteso) {
        assertEquals(atteso, calc.somma(a, b));
    }
}
