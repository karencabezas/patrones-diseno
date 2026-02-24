package ejemplo2;

import java.util.HashMap;
import java.util.Map;

/**
 * Servicio de autenticación.
 * Valida credenciales y delega la gestión de sesiones al SessionManager (Singleton).
 */
public class AuthService {

    // Base de datos simulada de usuarios registrados
    private final Map<String, User> usersDB = new HashMap<>();

    public AuthService() {
        // Usuarios precargados (en producción vendrían de una BD real)
        usersDB.put("admin",   new User("admin",   hash("admin123"),   "ADMIN"));
        usersDB.put("carlos",  new User("carlos",  hash("carlos456"),  "USER"));
        usersDB.put("ana",     new User("ana",     hash("ana789"),     "USER"));
    }

    /**
     * Proceso de login:
     * 1. Valida credenciales
     * 2. Crea sesión en el SessionManager (Singleton)
     * 3. Retorna el token de sesión
     */
    public String login(String username, String password) {
        System.out.println("\n[AuthService] Intento de login: " + username);

        User user = usersDB.get(username);

        if (user == null || !user.getPasswordHash().equals(hash(password))) {
            System.out.println("[AuthService] Credenciales invalidas para: " + username);
            return null;
        }

        // Usa el Singleton para crear la sesión
        String token = SessionManager.getInstance().createSession(user);
        System.out.println("[AuthService] Login exitoso. Rol: " + user.getRole());
        return token;
    }

    /**
     * Proceso de logout:
     * Delega al SessionManager para cerrar la sesión.
     */
    public void logout(String token) {
        System.out.println("\n[AuthService] Cerrando sesión...");
        SessionManager.getInstance().closeSession(token);
    }

    /**
     * Verifica si el token tiene acceso a un recurso protegido.
     */
    public boolean hasAccess(String token, String requiredRole) {
        User user = SessionManager.getInstance().getUserFromSession(token);
        if (user == null) {
            System.out.println("[AuthService] Acceso denegado: sesion invalida o expirada.");
            return false;
        }
        boolean allowed = user.getRole().equals(requiredRole) || user.getRole().equals("ADMIN");
        System.out.println("[AuthService] Acceso " + (allowed ? "PERMITIDO" : "DENEGADO")
                + " para " + user.getUsername() + " al recurso [" + requiredRole + "]");
        return allowed;
    }

    // Simulación simple de hash (en producción usar BCrypt)
    private String hash(String password) {
        return "HASH_" + password.hashCode();
    }
}
