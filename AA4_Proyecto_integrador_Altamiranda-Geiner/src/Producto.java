// Reuní en esta clase el nombre que comparten las comidas y las bebidas.
public abstract class Producto {
    private final String nombre;

    // Cada subclase me pasa su nombre al construir el producto.
    protected Producto(String nombre) {
        this.nombre = nombre;
    }

    // Cada tipo de producto define su categoría. Así puedo usar ambos en la misma lista.
    public abstract String categoria();

    // Swing usa esta descripción al mostrar el producto en la lista.
    @Override
    public String toString() {
        return categoria() + " - " + nombre;
    }
}
