public final class Comida extends Producto {
    public Comida(String nombre) {
        // Aprovecho el mismo constructor que las bebidas para guardar el nombre del alimento.
        super(nombre);
    }

    // Esta versión de categoria() permite mostrar, por ejemplo, «Comida - Sándwich».
    @Override
    public String categoria() {
        return "Comida";
    }
}
