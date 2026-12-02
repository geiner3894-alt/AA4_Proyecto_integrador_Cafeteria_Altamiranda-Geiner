public final class Bebida extends Producto {
    public Bebida(String nombre) {
        // Paso el nombre al constructor de Producto, que ya se encarga de guardarlo.
        super(nombre);
    }

    // Cuando la lista muestra un café, usa esta categoría para armar su descripción.
    @Override
    public String categoria() {
        return "Bebida";
    }
}
