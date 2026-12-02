import java.math.BigDecimal;

// Definí un solo método para poder representar cada promoción con una lambda.
@FunctionalInterface
public interface ReglaDescuento {
    // La regla recibe el monto y devuelve el dinero que se rebaja del pedido.
    BigDecimal descuento(BigDecimal monto);
}
