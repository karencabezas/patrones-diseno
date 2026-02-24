package ejemplo2;

public class Main {

    public static void main(String[] args) {

        AuthService auth = new AuthService();

        System.out.println("=== DEMO: Singleton - Gestión de Sesiones ===");

        // --- Login exitoso ---
        String tokenCarlos = auth.login("carlos", "carlos456");

        // --- Login fallido ---
        String tokenInvalido = auth.login("carlos", "passwordmala");

        // --- Segundo usuario ---
        String tokenAdmin = auth.login("admin", "admin123");

        // --- Verificar sesiones activas (misma instancia Singleton) ---
        System.out.println("\n[Main] Sesiones activas: "
                + SessionManager.getInstance().getActiveSessionCount());

        // --- Comprobar que es la misma instancia ---
        SessionManager s1 = SessionManager.getInstance();
        SessionManager s2 = SessionManager.getInstance();
        System.out.println("\n[Main] ¿s1 == s2? " + (s1 == s2)); // true siempre

        // --- Control de acceso por rol ---
        System.out.println("\n=== Control de acceso ===");
        auth.hasAccess(tokenCarlos, "ADMIN");   // DENEGADO
        auth.hasAccess(tokenAdmin,  "ADMIN");   // PERMITIDO
        auth.hasAccess(tokenCarlos, "USER");    // PERMITIDO

        // --- Logout ---
        auth.logout(tokenCarlos);

        // --- Intentar usar token tras logout ---
        System.out.println("\n[Main] Intentando usar token de carlos tras logout...");
        auth.hasAccess(tokenCarlos, "USER");    // DENEGADO: sesión cerrada

        System.out.println("\n[Main] Sesiones activas al final: "
                + SessionManager.getInstance().getActiveSessionCount());
    }
}
