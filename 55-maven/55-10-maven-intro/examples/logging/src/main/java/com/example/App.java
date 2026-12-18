package com.example;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class App {

    private static final Logger LOGGER = LoggerFactory.getLogger(App.class);

    public static void main(String[] args) {
        LOGGER.trace("Messaggio di traccia");
        LOGGER.debug("Messaggio di debug");

        String utente = "Mario";
        LOGGER.info("L'utente {} ha effettuato l'accesso", utente);
        LOGGER.warn("Spazio su disco quasi esaurito");

        try {
            dividi(10, 0);
        } catch (ArithmeticException e) {
            LOGGER.error("Divisione non riuscita", e);
        }
    }

    private static int dividi(int dividendo, int divisore) {
        return dividendo / divisore;
    }
}
