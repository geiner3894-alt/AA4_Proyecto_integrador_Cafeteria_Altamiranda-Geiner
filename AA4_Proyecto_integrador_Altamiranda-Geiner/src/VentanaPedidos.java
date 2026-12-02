import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.sql.SQLException;
import javax.swing.*;

public class VentanaPedidos extends JPanel {
    // Recibo por separado la regla de cálculo y el objeto que guarda las ventas.
    private final RegistroPedidos registro;
    private final ReglaDescuento regla;
    // El monto se escribe a mano y la lista permite elegir una bebida o una comida.
    private final JTextField monto = new JTextField(12);
    private final JComboBox<Producto> productos = new JComboBox<>(
            new Producto[]{new Bebida("Café"), new Comida("Sándwich")});
    private final JTextArea salida = new JTextArea(9, 42);
    private final JButton calcular = new JButton("Calcular Descuento");
    // Recuerdo si la base abrió correctamente al iniciar el formulario.
    private boolean disponible;

    public VentanaPedidos(RegistroPedidos registro, ReglaDescuento regla) {
        super(new BorderLayout(8, 8));
        this.registro = registro;
        this.regla = regla;
        setBorder(BorderFactory.createEmptyBorder(14, 14, 14, 14));
        // Alineo el producto y el monto con sus etiquetas en dos filas.
        JPanel campos = new JPanel(new GridLayout(2, 2, 8, 8));
        campos.add(new JLabel("Producto"));
        campos.add(productos);
        campos.add(new JLabel("Monto del pedido ($)"));
        campos.add(monto);
        add(campos, BorderLayout.NORTH);
        // El resultado se puede leer y recorrer aunque el mensaje de error sea largo.
        salida.setEditable(false);
        salida.setLineWrap(true);
        salida.setWrapStyleWord(true);
        add(new JScrollPane(salida), BorderLayout.CENTER);
        add(calcular, BorderLayout.SOUTH);
        // Conecto el clic con el método que lee los campos y procesa el pedido.
        calcular.addActionListener(evento -> registrarPedido());
        comprobarConexion();
    }

    private void comprobarConexion() {
        try {
            // Compruebo la conexión al abrir la pantalla, antes de recibir el primer pedido.
            int cantidad = registro.iniciar();
            disponible = true;
            salida.setText("Conexión exitosa con SQLite. Pedidos guardados: " + cantidad);
        } catch (ClassNotFoundException e) {
            salida.setText("Falta el controlador JDBC de SQLite. Detalle: " + e.getMessage());
        } catch (SQLException e) {
            salida.setText("No se pudo abrir o preparar la base de datos. Detalle: " + e.getMessage());
        }
    }

    private void registrarPedido() {
        try {
            Producto producto = (Producto) productos.getSelectedItem();
            // Paso el texto y la selección al modelo, que valida el monto y calcula la rebaja.
            Pedido pedido = Pedido.calcular(producto, monto.getText(), regla);
            salida.setText("Producto: " + producto + "\nMonto: $" + pedido.monto()
                    + "\nDescuento: $" + pedido.descuento() + "\nTotal a pagar: $" + pedido.total());
            // El cálculo también funciona cuando la base está fuera de servicio.
            if (disponible) {
                // Confirmo el guardado en pantalla después de que termina el INSERT.
                registro.guardar(pedido);
                salida.append("\nPedido guardado en SQLite.");
            } else {
                salida.append("\nPedido sin guardar: base de datos no disponible.");
            }
        } catch (IllegalArgumentException e) {
            // Muestro el motivo de la validación para que el usuario pueda corregir el monto.
            salida.setText(e.getMessage());
        } catch (SQLException e) {
            salida.append("\nNo se pudo guardar el pedido. Detalle: " + e.getMessage());
        }
    }
}
