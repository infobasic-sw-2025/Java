package com.example;

import com.example.controller.StudenteController;
import com.example.service.StudenteService;
import io.javalin.Javalin;

public class App {

    public static void main(String[] args) {
        // Creare ed avviare il server (7070)
        Javalin app = Javalin.create().start(7070);

        // Creiamo una rotta di test (/hello)
        app.get("/hello", ctx -> ctx.result("Ciao dalla 2SW!"));

        // Dove faccio il new di StudenteService? In App oppure nel Controller?
        // Metto in App per separazione responsabilità tra classi
        StudenteService service = new StudenteService();
        StudenteController controller = new StudenteController(service);
        controller.registraRotte(app);

        // Le eccezioni diventano risposte 400
        app.exception(NumberFormatException.class, (e, ctx) ->
                ctx.status(400).result("L'id deve essere un numero"));
        app.exception(IllegalArgumentException.class, (e, ctx) ->
                ctx.status(400).result(e.getMessage()));
    }
}
