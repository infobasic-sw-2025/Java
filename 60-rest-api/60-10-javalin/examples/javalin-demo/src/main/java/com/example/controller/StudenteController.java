package com.example.controller;

import com.example.model.Studente;
import com.example.service.StudenteService;
import io.javalin.Javalin;
import io.javalin.http.Context; // occhio agli import corretti
import lombok.RequiredArgsConstructor;

// Controller lega la richiesta HTTP invocando il Service corrispondente e scrive la risposta
// @RequiredArgsConstructor genera il costruttore con i campi final
@RequiredArgsConstructor
public class StudenteController {

    private final StudenteService service;

    public void registraRotte(Javalin app) {
        // negli endpoint devo mettere il nome dell'entità (studenti) e i metodi
        // HTTP discriminano quale metodo invocare

        // this::trovaTutti invoco in maniera funzionale il metodo trovaTutti di questo controller
        app.get("/studenti", this::trovaTutti);
        app.get("/studenti/{id}", this::trovaPerId);
        app.post("/studenti", this::aggiungi);
        app.delete("/studenti/{id}", this::elimina);
    }

    private void trovaTutti(Context ctx) {
        ctx.json(service.trovaTutti());
    }

    private void trovaPerId(Context ctx) {
        int id = Integer.parseInt(ctx.pathParam("id"));
        Studente s = service.trovaPerId(id);
        if (s == null) {
            ctx.status(404).result("Studente " + id + " non trovato");
        } else {
            ctx.json(s);
        }
    }

    private void aggiungi(Context ctx) {
        Studente nuovo = ctx.bodyAsClass(Studente.class);
        ctx.status(201).json(service.aggiungi(nuovo));
    }

    private void elimina(Context ctx) {
        int id = Integer.parseInt(ctx.pathParam("id"));
        if (service.elimina(id)) {
            ctx.status(204);
        } else {
            ctx.status(404).result("Studente " + id + " non trovato");
        }
    }
}
