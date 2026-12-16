import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import controller.*;
import dao.*;
import exception.ResourceNotFoundException;
import io.javalin.Javalin;
import io.javalin.json.JavalinJackson;
import model.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.LocalDate;

/**
 * Main class per l'applicazione Turista Facoltoso.
 * Configura Javalin e definisce tutte le routes REST API.
 */
public class Main {
    private static final Logger logger = LoggerFactory.getLogger(Main.class);

    public static void main(String[] args) {
        // Configura ObjectMapper per supportare LocalDate
        ObjectMapper objectMapper = new ObjectMapper();
        objectMapper.registerModule(new JavaTimeModule());
        objectMapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);

        // Inizializza Javalin con Jackson configurato
        Javalin app = Javalin.create(config -> {
            config.jsonMapper(new JavalinJackson(objectMapper, true));
        });

        // Inizializza i controller
        UserController userController = new UserController();
        HostController hostController = new HostController();
        AbitazioneController abitazioneController = new AbitazioneController();
        PrenotazioneController prenotazioneController = new PrenotazioneController();
        FeedbackController feedbackController = new FeedbackController();

        // Gestione eccezioni globale
        app.exception(ResourceNotFoundException.class, (e, ctx) -> {
            logger.warn("Risorsa non trovata: {}", e.getMessage());
            ctx.status(404).json(java.util.Map.of("error", e.getMessage()));
        });

        app.exception(IllegalArgumentException.class, (e, ctx) -> {
            logger.warn("Argomento non valido: {}", e.getMessage());
            ctx.status(400).json(java.util.Map.of("error", e.getMessage()));
        });

        app.exception(Exception.class, (e, ctx) -> {
            logger.error("Errore interno: {}", e.getMessage(), e);
            ctx.status(500).json(java.util.Map.of("error", "Errore interno del server"));
        });

        // === ROUTES ===

        // Users
        app.get("/users", userController::getAll);
        app.get("/users/{id}", userController::getById);
        app.post("/users", userController::create);
        app.delete("/users/{id}", userController::delete);

        // Hosts
        app.get("/hosts", hostController::getAll);
        app.get("/hosts/super-hosts", hostController::getAllSuperHosts);
        app.get("/hosts/top-ultimo-mese", hostController::getHostConPiuPrenotazioniUltimoMese);
        app.get("/hosts/{id}", hostController::getById);
        app.get("/hosts/codice/{codice}/abitazioni", hostController::getAbitazioniByCodiceHost);
        app.post("/hosts", hostController::create);
        app.delete("/hosts/{id}", hostController::delete);

        // Abitazioni
        app.get("/abitazioni", abitazioneController::getAll);
        app.get("/abitazioni/piu-gettonata", abitazioneController::getAbitazionePiuGettonata);
        app.get("/abitazioni/media-posti-letto", abitazioneController::getMediaPostiLetto);
        app.get("/abitazioni/{id}", abitazioneController::getById);
        app.post("/abitazioni", abitazioneController::create);
        app.delete("/abitazioni/{id}", abitazioneController::delete);

        // Prenotazioni
        app.get("/prenotazioni", prenotazioneController::getAll);
        app.get("/prenotazioni/top-utenti", prenotazioneController::getTop5UtentiPerGiorni);
        app.get("/prenotazioni/ultima/user/{userId}", prenotazioneController::getUltimaByUserId);
        app.get("/prenotazioni/{id}", prenotazioneController::getById);
        app.post("/prenotazioni", prenotazioneController::create);
        app.delete("/prenotazioni/{id}", prenotazioneController::delete);

        // Feedbacks
        app.get("/feedbacks", feedbackController::getAll);
        app.get("/feedbacks/host/{hostId}", feedbackController::getByHostId);
        app.get("/feedbacks/{id}", feedbackController::getById);
        app.post("/feedbacks", feedbackController::create);
        app.delete("/feedbacks/{id}", feedbackController::delete);

        // Route di benvenuto
        app.get("/", ctx -> ctx.json(java.util.Map.of(
            "message", "Benvenuto in Turista Facoltoso API",
            "endpoints", java.util.List.of(
                "GET /users - Lista utenti",
                "GET /hosts - Lista host",
                "GET /hosts/super-hosts - Lista super-host",
                "GET /hosts/top-ultimo-mese - Host con più prenotazioni ultimo mese",
                "GET /hosts/codice/{codice}/abitazioni - Abitazioni per codice host",
                "GET /abitazioni - Lista abitazioni",
                "GET /abitazioni/piu-gettonata - Abitazione più gettonata ultimo mese",
                "GET /abitazioni/media-posti-letto - Media posti letto",
                "GET /prenotazioni - Lista prenotazioni",
                "GET /prenotazioni/ultima/user/{userId} - Ultima prenotazione utente",
                "GET /prenotazioni/top-utenti - Top 5 utenti per giorni prenotati",
                "GET /feedbacks - Lista feedback"
            )
        )));

        // Carica dati di esempio
        caricaDatiEsempio();

        // Avvia il server
        app.start(7000);
        logger.info("Server avviato su http://localhost:7000");
    }

    /**
     * Carica dati di esempio per testare le API.
     */
    private static void caricaDatiEsempio() {
        logger.info("Caricamento dati di esempio...");

        UserDao userDao = UserDao.getInstance();
        HostDao hostDao = HostDao.getInstance();
        AbitazioneDao abitazioneDao = AbitazioneDao.getInstance();
        PrenotazioneDao prenotazioneDao = PrenotazioneDao.getInstance();
        FeedbackDao feedbackDao = FeedbackDao.getInstance();

        // Utenti
        User user1 = userDao.save(new User(null, "Mario", "Rossi", "mario@email.com", "Via Roma 1"));
        User user2 = userDao.save(new User(null, "Luca", "Bianchi", "luca@email.com", "Via Milano 2"));
        User user3 = userDao.save(new User(null, "Anna", "Verdi", "anna@email.com", "Via Napoli 3"));

        // Host
        Host host1 = hostDao.save(new Host(null, "Giuseppe", "Neri", "giuseppe@email.com", "Via Torino 4", "HOST001"));
        Host host2 = hostDao.save(new Host(null, "Francesca", "Blu", "francesca@email.com", "Via Firenze 5", "HOST002"));

        // Simula un super-host (100+ prenotazioni)
        host1.setTotalePrenotazioniRicevute(105);

        // Abitazioni
        LocalDate oggi = LocalDate.now();
        Abitazione ab1 = abitazioneDao.save(new Abitazione(null, "Casa al Mare", "Via Litoranea 1",
                4, 6, 2, 120.0, oggi.minusMonths(6), oggi.plusMonths(6), "HOST001"));
        Abitazione ab2 = abitazioneDao.save(new Abitazione(null, "Appartamento Centro", "Via Centrale 10",
                2, 4, 3, 80.0, oggi.minusMonths(3), oggi.plusMonths(3), "HOST001"));
        Abitazione ab3 = abitazioneDao.save(new Abitazione(null, "Villa Collina", "Via Panoramica 5",
                5, 8, 0, 200.0, oggi.minusMonths(2), oggi.plusMonths(4), "HOST002"));

        // Prenotazioni (alcune nell'ultimo mese)
        Prenotazione p1 = prenotazioneDao.save(new Prenotazione(null,
                oggi.minusDays(25), oggi.minusDays(20), ab1.getId(), user1.getId()));
        Prenotazione p2 = prenotazioneDao.save(new Prenotazione(null,
                oggi.minusDays(15), oggi.minusDays(10), ab1.getId(), user2.getId()));
        Prenotazione p3 = prenotazioneDao.save(new Prenotazione(null,
                oggi.minusDays(10), oggi.minusDays(5), ab2.getId(), user1.getId()));
        Prenotazione p4 = prenotazioneDao.save(new Prenotazione(null,
                oggi.minusDays(5), oggi, ab3.getId(), user3.getId()));

        // Feedback
        feedbackDao.save(new Feedback(null, "Ottima esperienza", "Casa bellissima, torneremo!",
                5, p1.getId(), host1.getId()));
        feedbackDao.save(new Feedback(null, "Buono", "Tutto ok, un po' rumoroso",
                4, p2.getId(), host1.getId()));
        feedbackDao.save(new Feedback(null, "Fantastico", "Villa meravigliosa con vista mozzafiato",
                5, p4.getId(), host2.getId()));

        logger.info("Dati di esempio caricati con successo!");
    }
}
