package ejemplo3;

public class Main {

    public static void main(String[] args) {

        System.out.println("╔══════════════════════════════════════════════╗");
        System.out.println("║   DEMO: Patron Composite — Combos BurgerApp  ║");
        System.out.println("╚══════════════════════════════════════════════╝");

        // ── Productos individuales (LEAF) ──────────────────────────────────
        MenuItem hamburguesa    = new MenuItem("Classic Burger",      8.50, "HAMBURGUESA");
        MenuItem hamburguesaDoble = new MenuItem("Double Burger",    11.00, "HAMBURGUESA");
        MenuItem papas          = new MenuItem("Papas Fritas",        3.50, "PAPAS");
        MenuItem papasMedianas  = new MenuItem("Papas Medianas",      2.80, "PAPAS");
        MenuItem bebida         = new MenuItem("Refresco Grande",     3.00, "BEBIDA");
        MenuItem bebidaMediana  = new MenuItem("Refresco Mediano",    2.50, "BEBIDA");
        MenuItem postre         = new MenuItem("McFlurry Oreo",       3.00, "POSTRE");
        MenuItem nuggets        = new MenuItem("Nuggets x6",          4.50, "EXTRA");
        MenuItem ensalada       = new MenuItem("Ensalada Caesar",     4.00, "EXTRA");

        // ── Combo Simple (COMPOSITE nivel 1) ──────────────────────────────
        // Hamburguesa + Papas + Bebida con 10% descuento
        Combo comboSimple = new Combo("Combo Simple", 0.10);
        comboSimple.agregar(hamburguesa);
        comboSimple.agregar(papasMedianas);
        comboSimple.agregar(bebidaMediana);

        // ── Combo Doble (COMPOSITE nivel 1) ───────────────────────────────
        // Hamburguesa doble + Papas + Bebida + Postre con 15% descuento
        Combo comboDoble = new Combo("Combo Doble", 0.15);
        comboDoble.agregar(hamburguesaDoble);
        comboDoble.agregar(papas);
        comboDoble.agregar(bebida);
        comboDoble.agregar(postre);

        // ── Combo Familiar (COMPOSITE nivel 2 — contiene otros combos) ────
        // 2x Combo Simple + 1x Combo Doble + Nuggets compartidos
        // Con 20% adicional de descuento sobre el total
        Combo comboFamiliar = new Combo("Combo Familiar (x4 personas)", 0.20);
        comboFamiliar.agregar(comboSimple);       // Combo anidado
        comboFamiliar.agregar(comboSimple);       // Segundo combo simple
        comboFamiliar.agregar(comboDoble);        // Combo anidado
        comboFamiliar.agregar(nuggets);           // Item individual
        comboFamiliar.agregar(ensalada);          // Item individual

        // ── Mostrar menú completo ──────────────────────────────────────────
        System.out.println("\n====== MENU INDIVIDUAL ======");
        System.out.println("\n  Productos disponibles:");
        hamburguesa.mostrar("  ");
        hamburguesaDoble.mostrar("  ");
        papas.mostrar("  ");
        papasMedianas.mostrar("  ");
        bebida.mostrar("  ");
        bebidaMediana.mostrar("  ");
        postre.mostrar("  ");
        nuggets.mostrar("  ");
        ensalada.mostrar("  ");

        System.out.println("\n\n====== COMBOS DISPONIBLES ======");
        comboSimple.mostrar("  ");
        comboDoble.mostrar("  ");
        comboFamiliar.mostrar("  ");   // Arbol de 2 niveles de profundidad

        // ── Demostrar polimorfismo del patron ──────────────────────────────
        System.out.println("\n\n====== TRATANDO TODO COMO MenuComponent ======");
        System.out.println("  (el cliente no distingue entre Item y Combo)");

        MenuComponent[] catalogo = { hamburguesa, papas, comboSimple, comboDoble, comboFamiliar };

        for (MenuComponent componente : catalogo) {
            System.out.printf("  %-35s -> $%.2f%n",
                    componente.getNombre(), componente.getPrecio());
        }

        // ── Comparacion de precios ─────────────────────────────────────────
        System.out.println("\n\n====== AHORRO VS. PRECIO SIN COMBO ======");
        double precioSueltoSimple = hamburguesa.getPrecio()
                + papasMedianas.getPrecio()
                + bebidaMediana.getPrecio();
        System.out.printf("  Combo Simple  — precio suelto: $%.2f | con combo: $%.2f | ahorro: $%.2f%n",
                precioSueltoSimple, comboSimple.getPrecio(),
                precioSueltoSimple - comboSimple.getPrecio());
    }
}
