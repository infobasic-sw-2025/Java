package controller;

import dao.UserDao;
import exception.ResourceNotFoundException;
import io.javalin.http.Context;
import model.User;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

/**
 * Controller REST per la gestione degli utenti.
 */
public class UserController {
    private static final Logger logger = LoggerFactory.getLogger(UserController.class);
    private final UserDao userDao = UserDao.getInstance();

    public void getAll(Context ctx) {
        logger.info("GET /users - Recupero tutti gli utenti");
        List<User> users = userDao.findAll();
        ctx.json(users);
    }

    public void getById(Context ctx) {
        Long id = Long.parseLong(ctx.pathParam("id"));
        logger.info("GET /users/{} - Recupero utente", id);

        User user = userDao.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User", id));
        ctx.json(user);
    }

    public void create(Context ctx) {
        logger.info("POST /users - Creazione utente");
        User user = ctx.bodyAsClass(User.class);
        User saved = userDao.save(user);
        ctx.status(201).json(saved);
    }

    public void delete(Context ctx) {
        Long id = Long.parseLong(ctx.pathParam("id"));
        logger.info("DELETE /users/{} - Eliminazione utente", id);
        userDao.delete(id);
        ctx.status(204);
    }
}
