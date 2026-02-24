package ejemplo2;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/**
 * SINGLETON - SessionManager
 *
 * Solo puede existir UNA instancia que gestione todas las sesiones activas.
 * Si hubiera múltiples instancias, cada una tendría su propio mapa de sesiones
 * y un usuario podría autenticarse varias veces sin que el sistema lo detecte.
 */
public class SessionManager {

    // La única instancia (volatile para seguridad en multithreading)
    private static volatile SessionManager instance;

    // Mapa: token -> datos de sesión
    private final Map<String, SessionData> activeSessions = new HashMap<>();

    // Tiempo máximo de sesión en minutos
    private static final int SESSION_TIMEOUT_MINUTES = 30;

    // Constructor privado: nadie puede hacer new SessionManager()
    private SessionManager() {
        System.out.println("[SessionManager] Instancia creada.");
    }

    // Double-checked locking para thread safety
    public static SessionManager getInstance() {
        if (instance == null) {
            synchronized (SessionManager.class) {
                if (instance == null) {
                    instance = new SessionManager();
                }
            }
        }
        return instance;
    }

    // Crea una nueva sesión y retorna el token
    public String createSession(User user) {
        String token = UUID.randomUUID().toString();
        SessionData session = new SessionData(user, LocalDateTime.now());
        activeSessions.put(token, session);
        System.out.println("[SessionManager] Sesión creada para: " + user.getUsername() + " | Token: " + token);
        return token;
    }

    // Verifica si un token es válido y no ha expirado
    public boolean isValidSession(String token) {
        SessionData session = activeSessions.get(token);
        if (session == null) return false;

        boolean expired = session.getCreatedAt()
                .plusMinutes(SESSION_TIMEOUT_MINUTES)
                .isBefore(LocalDateTime.now());

        if (expired) {
            activeSessions.remove(token);
            System.out.println("[SessionManager] Sesión expirada y eliminada: " + token);
            return false;
        }
        return true;
    }

    // Obtiene el usuario de una sesión activa
    public User getUserFromSession(String token) {
        if (!isValidSession(token)) return null;
        return activeSessions.get(token).getUser();
    }

    // Cierra la sesión (logout)
    public void closeSession(String token) {
        SessionData session = activeSessions.remove(token);
        if (session != null) {
            System.out.println("[SessionManager] Sesión cerrada para: " + session.getUser().getUsername());
        }
    }

    public int getActiveSessionCount() {
        return activeSessions.size();
    }

    // Clase interna para almacenar datos de la sesión
    private static class SessionData {
        private final User user;
        private final LocalDateTime createdAt;

        SessionData(User user, LocalDateTime createdAt) {
            this.user = user;
            this.createdAt = createdAt;
        }

        User getUser() { return user; }
        LocalDateTime getCreatedAt() { return createdAt; }
    }
}
