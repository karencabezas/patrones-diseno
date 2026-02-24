package ejemplo3;

import java.util.ArrayList;
import java.util.List;

/**
 * COMPOSITE (Compuesto) — agrupa MenuComponents que pueden ser
 * productos individuales (MenuItem) u otros combos (Combo anidado).
 *
 * El precio total se calcula recursivamente sumando todos sus hijos.
 * Un Combo puede contener otros Combos, formando un árbol de N niveles.
 */
public class Combo extends MenuComponent {

    private final String nombre;
    private final double descuento; // porcentaje de descuento (ej: 0.10 = 10%)
    private final List<MenuComponent> items = new ArrayList<>();

    public Combo(String nombre, double descuento) {
        this.nombre    = nombre;
        this.descuento = descuento;
    }

    @Override
    public void agregar(MenuComponent componente) {
        items.add(componente);
    }

    @Override
    public void eliminar(MenuComponent componente) {
        items.remove(componente);
    }

    @Override
    public String getNombre() { return nombre; }

    /**
     * Precio total = suma recursiva de hijos con descuento aplicado.
     * Si el combo contiene otro combo, ese combo ya aplica su propio descuento.
     */
    @Override
    public double getPrecio() {
        double subtotal = items.stream()
                .mapToDouble(MenuComponent::getPrecio)
                .sum();
        return subtotal * (1 - descuento);
    }

    /**
     * Muestra el árbol completo con indentación para reflejar la jerarquía.
     */
    @Override
    public void mostrar(String indent) {
        System.out.printf("%n%s+-- COMBO: %-22s  (descuento: %.0f%%)%n",
                indent, nombre, descuento * 100);
        System.out.printf("%s    Subtotal sin descuento: $%.2f%n",
                indent, getPrecioSinDescuento());
        System.out.printf("%s    TOTAL con descuento:    $%.2f%n",
                indent, getPrecio());
        System.out.printf("%s    Incluye:%n", indent);

        for (MenuComponent item : items) {
            item.mostrar(indent + "      ");
        }
    }

    private double getPrecioSinDescuento() {
        return items.stream().mapToDouble(MenuComponent::getPrecio).sum();
    }
}
