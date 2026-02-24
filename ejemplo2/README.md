# Ejemplo 2 — Patrón Singleton: Gestión de Sesiones de Usuario

## Descripción

Implementación del patrón **Singleton** aplicado a un sistema de autenticación y gestión de sesiones.

El `SessionManager` es la clase Singleton: garantiza que exista **una sola instancia** en toda la aplicación que centralice todas las sesiones activas. Si existieran múltiples instancias, cada una tendría su propio mapa de sesiones y el sistema perdería consistencia (un usuario podría tener sesiones duplicadas sin que el sistema lo detecte).

---

## Estructura de archivos

```
ejemplo2/
├── User.java           # Entidad que representa a un usuario
├── SessionManager.java # SINGLETON — gestiona todas las sesiones activas
├── AuthService.java    # Servicio de autenticación (usa el Singleton)
└── Main.java           # Demo del flujo completo
```

---

## Diagrama de Clases

```mermaid
classDiagram
    direction TB

    class Main {
        +main(args: String[]) void
    }

    class AuthService {
        -usersDB: Map~String, User~
        +AuthService()
        +login(username: String, password: String) String
        +logout(token: String) void
        +hasAccess(token: String, requiredRole: String) boolean
        -hash(password: String) String
    }

    class SessionManager {
        -instance: SessionManager$
        -activeSessions: Map~String, SessionData~
        -SESSION_TIMEOUT_MINUTES: int$
        -SessionManager()
        +getInstance()$ SessionManager
        +createSession(user: User) String
        +isValidSession(token: String) boolean
        +getUserFromSession(token: String) User
        +closeSession(token: String) void
        +getActiveSessionCount() int
    }

    class SessionData {
        -user: User
        -createdAt: LocalDateTime
        +getUser() User
        +getCreatedAt() LocalDateTime
    }

    class User {
        -username: String
        -passwordHash: String
        -role: String
        +getUsername() String
        +getPasswordHash() String
        +getRole() String
    }

    Main --> AuthService : usa
    AuthService --> SessionManager : getInstance()
    SessionManager --> SessionData : crea y almacena
    SessionData --> User : contiene
    AuthService --> User : valida credenciales
    SessionManager ..> SessionManager : instance (self-reference Singleton)
```

> **Nota Singleton:** `instance` y `getInstance()` están marcados con `$` (static). El constructor es privado, lo que impide instanciación directa desde fuera de la clase.

---

## Diagrama de Secuencia

### Flujo completo: Login → Acceso → Logout

```mermaid
sequenceDiagram
    actor Cliente
    participant Main
    participant AuthService
    participant SessionManager
    participant SessionData

    Note over SessionManager: Singleton (una sola instancia)

    %% ── LOGIN EXITOSO ──
    rect rgb(220, 240, 220)
        Note over Main, SessionManager: Login exitoso
        Main->>AuthService: login("carlos", "carlos456")
        AuthService->>AuthService: hash("carlos456")
        AuthService->>AuthService: buscar usuario en usersDB
        AuthService->>SessionManager: getInstance()
        SessionManager-->>AuthService: instancia única
        AuthService->>SessionManager: createSession(user)
        SessionManager->>SessionData: new SessionData(user, now())
        SessionManager-->>AuthService: token (UUID)
        AuthService-->>Main: token
    end

    %% ── LOGIN FALLIDO ──
    rect rgb(255, 220, 220)
        Note over Main, AuthService: Login fallido (credenciales incorrectas)
        Main->>AuthService: login("carlos", "passwordmala")
        AuthService->>AuthService: hash no coincide
        AuthService-->>Main: null
    end

    %% ── VERIFICACIÓN DE SINGLETON ──
    rect rgb(220, 220, 255)
        Note over Main, SessionManager: Verificación de instancia única
        Main->>SessionManager: getInstance() → s1
        Main->>SessionManager: getInstance() → s2
        Note over Main: s1 == s2 → true
    end

    %% ── CONTROL DE ACCESO ──
    rect rgb(255, 245, 200)
        Note over Main, SessionManager: Control de acceso por rol
        Main->>AuthService: hasAccess(tokenCarlos, "ADMIN")
        AuthService->>SessionManager: getInstance()
        SessionManager-->>AuthService: instancia única
        AuthService->>SessionManager: getUserFromSession(token)
        SessionManager->>SessionManager: isValidSession(token)
        SessionManager-->>AuthService: user (rol=USER)
        AuthService-->>Main: false (DENEGADO)

        Main->>AuthService: hasAccess(tokenAdmin, "ADMIN")
        AuthService->>SessionManager: getUserFromSession(token)
        SessionManager-->>AuthService: user (rol=ADMIN)
        AuthService-->>Main: true (PERMITIDO)
    end

    %% ── LOGOUT ──
    rect rgb(240, 220, 255)
        Note over Main, SessionManager: Logout y acceso post-logout
        Main->>AuthService: logout(tokenCarlos)
        AuthService->>SessionManager: getInstance()
        SessionManager-->>AuthService: instancia única
        AuthService->>SessionManager: closeSession(tokenCarlos)
        SessionManager->>SessionManager: eliminar sesión del mapa

        Main->>AuthService: hasAccess(tokenCarlos, "USER")
        AuthService->>SessionManager: getUserFromSession(tokenCarlos)
        SessionManager-->>AuthService: null (sesión no existe)
        AuthService-->>Main: false (DENEGADO)
    end
```

---

## Clave del patrón Singleton aplicado aquí

| Característica | Implementación |
|---|---|
| **Constructor privado** | `private SessionManager()` — nadie puede hacer `new SessionManager()` |
| **Instancia estática** | `private static volatile SessionManager instance` |
| **Acceso global** | `SessionManager.getInstance()` desde cualquier clase |
| **Thread safety** | Double-checked locking con `synchronized` y `volatile` |
| **Estado compartido** | Un solo `activeSessions` accesible desde toda la app |

---

## Ejecución

```bash
# Desde la raíz del proyecto
javac ejemplo2/*.java
java ejemplo2.Main
```

### Salida esperada

```
=== DEMO: Singleton - Gestión de Sesiones ===

[AuthService] Intento de login: carlos
[SessionManager] Instancia creada.
[SessionManager] Sesión creada para: carlos | Token: <uuid>
[AuthService] Login exitoso. Rol: USER

[AuthService] Intento de login: carlos
[AuthService] Credenciales invalidas para: carlos

[AuthService] Intento de login: admin
[SessionManager] Sesión creada para: admin | Token: <uuid>
[AuthService] Login exitoso. Rol: ADMIN

[Main] Sesiones activas: 2
[Main] ¿s1 == s2? true

=== Control de acceso ===
[AuthService] Acceso DENEGADO para carlos al recurso [ADMIN]
[AuthService] Acceso PERMITIDO para admin al recurso [ADMIN]
[AuthService] Acceso PERMITIDO para carlos al recurso [USER]

[AuthService] Cerrando sesión...
[SessionManager] Sesión cerrada para: carlos

[Main] Intentando usar token de carlos tras logout...
[AuthService] Acceso denegado: sesion invalida o expirada.

[Main] Sesiones activas al final: 1
```

> El `SessionManager` se instancia **una sola vez** (se imprime `"Instancia creada."` únicamente en el primer login) y es reutilizado en todas las llamadas posteriores.
