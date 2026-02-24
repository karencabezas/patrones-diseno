package ejemplo3;

/**
 * LEAF (Hoja) — producto individual del menú.
 * No puede contener otros componentes.
 * Ejemplos: Hamburguesa, Papas, Bebida, Postre.
 */
public class MenuItem extends MenuComponent {

    private final String nombre;
    private final double precio;
    private final String categoria; // HAMBURGUESA, BEBIDA, PAPAS, POSTRE, EXTRA

    public MenuItem(String nombre, double precio, String categoria) {
        this.nombre    = nombre;
        this.precio    = precio;
        this.categoria = categoria;
    }

    @Override
    public String getNombre() { return nombre; }

    @Override
    public double getPrecio() { return precio; }

    @Override
    public void mostrar(String indent) {
        System.out.printf("%s[%s] %-25s  $%.2f%n", indent, categoria, nombre, precio);
    }
}
