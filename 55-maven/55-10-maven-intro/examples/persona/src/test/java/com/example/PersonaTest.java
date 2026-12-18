package com.example;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class PersonaTest {

    @Test
    @DisplayName("Il costruttore salva nome, cognome ed età")
    void creaPersona() {
        Persona persona = new Persona("Mario", "Rossi", 30);

        assertEquals("Mario", persona.getNome());
        assertEquals("Rossi", persona.getCognome());
        assertEquals(30, persona.getEta());
    }

    @Test
    @DisplayName("Il nome completo unisce nome e cognome")
    void nomeCompleto() {
        assertEquals("Mario Rossi", new Persona("Mario", "Rossi", 30).getNomeCompleto());
    }

    @Test
    @DisplayName("A 30 anni si è maggiorenni")
    void adultoMaggiorenne() {
        assertTrue(new Persona("Mario", "Rossi", 30).isMaggiorenne());
    }

    @Test
    @DisplayName("A 16 anni non si è maggiorenni")
    void minorenne() {
        assertFalse(new Persona("Luigi", "Verdi", 16).isMaggiorenne());
    }

    @Test
    @DisplayName("A 18 anni esatti si è maggiorenni")
    void diciottoAnni() {
        assertTrue(new Persona("Anna", "Bianchi", 18).isMaggiorenne());
    }

    @Test
    @DisplayName("Un'età negativa viene rifiutata")
    void etaNegativa() {
        assertThrows(IllegalArgumentException.class, () -> new Persona("Anna", "Bianchi", -1));
    }
}
