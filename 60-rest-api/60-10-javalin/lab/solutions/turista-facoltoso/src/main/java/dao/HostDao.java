package dao;

import model.Host;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * DAO per la gestione degli host.
 * Implementa pattern Singleton.
 */
public class HostDao {
    private static final Logger logger = LoggerFactory.getLogger(HostDao.class);
    private static HostDao instance;
    private Map<Long, Host> hosts;
    private Map<String, Host> hostsByCodice; // indice secondario per codice host
    private Long nextId;

    private HostDao() {
        this.hosts = new HashMap<>();
        this.hostsByCodice = new HashMap<>();
        this.nextId = 1L;
    }

    public static synchronized HostDao getInstance() {
        if (instance == null) {
            instance = new HostDao();
        }
        return instance;
    }

    public Host save(Host host) {
        if (host.getId() == null) {
            host.setId(nextId++);
        }
        hosts.put(host.getId(), host);
        hostsByCodice.put(host.getCodiceHost(), host);
        logger.info("Host salvato: {}", host);
        return host;
    }

    public Optional<Host> findById(Long id) {
        return Optional.ofNullable(hosts.get(id));
    }

    public Optional<Host> findByCodiceHost(String codiceHost) {
        return Optional.ofNullable(hostsByCodice.get(codiceHost));
    }

    public List<Host> findAll() {
        return new ArrayList<>(hosts.values());
    }

    /**
     * Restituisce tutti i super-host (host con >= 100 prenotazioni).
     */
    public List<Host> findAllSuperHost() {
        return hosts.values().stream()
                .filter(Host::isSuperHost)
                .collect(Collectors.toList());
    }

    public void delete(Long id) {
        Host host = hosts.remove(id);
        if (host != null) {
            hostsByCodice.remove(host.getCodiceHost());
        }
        logger.info("Host eliminato con id: {}", id);
    }

    public void clear() {
        hosts.clear();
        hostsByCodice.clear();
        nextId = 1L;
    }
}
