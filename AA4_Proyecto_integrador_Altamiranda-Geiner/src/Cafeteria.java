import java.math.BigDecimal;
import javax.swing.*;

public class Cafeteria {
    // Al llegar exactamente a diez se conserva el precio completo.
    // La lambda devuelve el 15 % del monto cuando supera diez; en los demás casos devuelve cero.
    static final ReglaDescuento PROMOCION = monto ->
            monto.compareTo(BigDecimal.TEN) > 0
            ? monto.multiply(new BigDecimal("0.15")) : BigDecimal.ZERO;

    public static void main(String[] args) {
        // Uso cafeteria.db por defecto. El argumento permite probar otra base desde la terminal.
        String url = args.length == 0 ? "jdbc:sqlite:cafeteria.db" : args[0];
        // Creo la ventana en el hilo que Swing usa para manejar la pantalla y los clics.
        SwingUtilities.invokeLater(() -> {
            JFrame ventana = new JFrame("Cafetería | Descuentos de pedidos");
            ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            // Entrego al formulario el registro y la promoción que utilizará al calcular un pedido.
            ventana.setContentPane(new VentanaPedidos(new RegistroPedidos(url), PROMOCION));
            // Ajusto la ventana a los controles y la centro antes de mostrarla.
            ventana.pack();
            ventana.setLocationRelativeTo(null);
            ventana.setVisible(true);
        });
    }
}
