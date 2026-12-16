package exception;

/**
 * Eccezione lanciata quando una risorsa richiesta non viene trovata.
 */
public class ResourceNotFoundException extends RuntimeException {

    public ResourceNotFoundException(String message) {
        super(message);
    }

    public ResourceNotFoundException(String resourceName, Long id) {
        super(resourceName + " non trovato con id: " + id);
    }

    public ResourceNotFoundException(String resourceName, String identifier) {
        super(resourceName + " non trovato con identificativo: " + identifier);
    }
}
