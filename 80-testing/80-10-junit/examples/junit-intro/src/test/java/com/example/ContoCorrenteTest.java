package com.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ContoCorrenteTest {

    private ContoCorrente conto;

    @BeforeEach
    void setUp() {
        conto = new ContoCorrente();
    }

    @Test
    @DisplayName("Un conto nuovo ha saldo zero")
    void saldoIniziale() {
        assertEquals(0, conto.getSaldo());
    }

    @Test
    @DisplayName("Il deposito aumenta il saldo")
    void deposito() {
        conto.deposita(100);
        assertEquals(100, conto.getSaldo());
    }

    @Test
    @DisplayName("Il prelievo diminuisce il saldo")
    void prelievo() {
        conto.deposita(100);
        conto.preleva(30);
        assertEquals(70, conto.getSaldo());
    }

    @Test
    @DisplayName("Un deposito negativo viene rifiutato")
    void depositoNegativo() {
        assertThrows(IllegalArgumentException.class, () -> conto.deposita(-50));
    }

    @Test
    @DisplayName("Un prelievo negativo viene rifiutato")
    void prelievoNegativo() {
        assertThrows(IllegalArgumentException.class, () -> conto.preleva(-10));
    }

    @Test
    @DisplayName("Non si preleva più del saldo")
    void prelievoTroppoAlto() {
        conto.deposita(50);

        IllegalArgumentException e = assertThrows(
                IllegalArgumentException.class,
                () -> conto.preleva(80));

        assertEquals("Saldo insufficiente", e.getMessage());
    }
}
