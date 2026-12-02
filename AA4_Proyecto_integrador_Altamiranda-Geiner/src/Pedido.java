import java.math.BigDecimal;
import java.math.RoundingMode;

// Agrupé en un pedido el producto elegido, el monto original y la rebaja calculada.
public record Pedido(Producto producto, BigDecimal monto, BigDecimal descuento) {
    public static Pedido calcular(Producto producto, String entrada, ReglaDescuento regla) {
        // Se acepta punto o coma decimal y hasta dos cifras de centavos.
        String texto = entrada.trim().replace(',', '.');
        // Esta validación descarta letras, signos negativos y montos con más de dos decimales.
        if (!texto.matches("[0-9]+([.][0-9]{1,2})?")) {
            throw new IllegalArgumentException("Escribe un monto positivo con máximo dos decimales.");
        }
        // Represento el dinero con dos decimales para conservar los centavos.
        BigDecimal monto = new BigDecimal(texto).setScale(2);
        // El cero tiene un formato válido, pero aquí se necesita un pedido con valor positivo.
        if (monto.signum() == 0) {
            throw new IllegalArgumentException("El monto debe ser mayor que cero.");
        }
        // Aplico la promoción recibida y redondeo al centavo. Por ejemplo, 1,505 queda en 1,51.
        BigDecimal rebaja = regla.descuento(monto).setScale(2, RoundingMode.HALF_UP);
        return new Pedido(producto, monto, rebaja);
    }

    public BigDecimal total() {
        // Resto la rebaja una sola vez para obtener lo que paga el cliente.
        return monto.subtract(descuento);
    }
}
