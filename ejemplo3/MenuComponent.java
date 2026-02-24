package ejemplo3;

/**
 * COMPONENT — interfaz común para hojas (MenuItem) y compuestos (Combo).
 * Tanto un producto individual como un combo completo responden
 * al mismo contrato: tienen nombre, precio y pueden mostrarse.
 */
public abstract class MenuComponent {

    // Operaciones que comparten hoja y compuesto
    public abstract String getNombre();
    public abstract double getPrecio();
    public abstract void mostrar(String indent);

    // Operaciones de gestión de hijos (solo tienen sentido en Combo)
    // Se proveen aquí con excepción para respetar el contrato uniforme
    public void agregar(MenuComponent componente) {
        throw new UnsupportedOperationException(
            getClass().getSimpleName() + " no soporta agregar elementos."
        );
    }

    public void eliminar(MenuComponent componente) {
        throw new UnsupportedOperationException(
            getClass().getSimpleName() + " no soporta eliminar elementos."
        );
    }
}
