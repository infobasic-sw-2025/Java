package dao;

import model.User;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * DAO per la gestione degli utenti.
 * Implementa pattern Singleton e usa HashMap per lo storage.
 */
public class UserDao {
    private static final Logger logger = LoggerFactory.getLogger(UserDao.class);
    private static UserDao instance;
    private Map<Long, User> users;
    private Long nextId;

    private UserDao() {
        this.users = new HashMap<>();
        this.nextId = 1L;
    }

    public static synchronized UserDao getInstance() {
        if (instance == null) {
            instance = new UserDao();
        }
        return instance;
    }

    public User save(User user) {
        if (user.getId() == null) {
            user.setId(nextId++);
        }
        users.put(user.getId(), user);
        logger.info("Utente salvato: {}", user);
        return user;
    }

    public Optional<User> findById(Long id) {
        return Optional.ofNullable(users.get(id));
    }

    public List<User> findAll() {
        return new ArrayList<>(users.values());
    }

    public void delete(Long id) {
        users.remove(id);
        logger.info("Utente eliminato con id: {}", id);
    }

    public void clear() {
        users.clear();
        nextId = 1L;
    }
}
