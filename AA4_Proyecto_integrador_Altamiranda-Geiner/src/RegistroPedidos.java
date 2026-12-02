import java.sql.*;

public class RegistroPedidos {
    // Guardo la dirección de la base para usarla al iniciar y al registrar cada venta.
    private final String url;

    public RegistroPedidos(String url) {
        this.url = url;
    }

    public int iniciar() throws ClassNotFoundException, SQLException {
        // Cargo el controlador primero para distinguir su ausencia de un fallo de conexión.
        Class.forName("org.sqlite.JDBC");
        // La tabla se conserva entre sesiones. Los importes se guardan con sus decimales exactos.
        String tabla = """
                CREATE TABLE IF NOT EXISTS pedidos (
                    id INTEGER PRIMARY KEY,
                    producto TEXT NOT NULL,
                    monto TEXT NOT NULL,
                    descuento TEXT NOT NULL,
                    total TEXT NOT NULL
                )
                """;
        // Al salir de este bloque, Java cierra los recursos aunque ocurra un error.
        try (Connection conexion = DriverManager.getConnection(url);
             Statement consulta = conexion.createStatement()) {
            consulta.executeUpdate(tabla);
            // Cuento los pedidos que ya existen para comprobar que se conservan entre sesiones.
            try (ResultSet filas = consulta.executeQuery("SELECT COUNT(*) FROM pedidos")) {
                // Paso a la única fila que devuelve COUNT y leo su primera columna.
                filas.next();
                return filas.getInt(1);
            }
        }
    }

    public void guardar(Pedido pedido) throws SQLException {
        // Cada signo de interrogación representa uno de los cuatro datos del pedido.
        String sql = "INSERT INTO pedidos(producto, monto, descuento, total) VALUES(?, ?, ?, ?)";
        // Al salir de este bloque, Java cierra los recursos aunque ocurra un error.
        try (Connection conexion = DriverManager.getConnection(url);
             PreparedStatement registro = conexion.prepareStatement(sql)) {
            // Asigno los valores en el mismo orden de las columnas del INSERT.
            registro.setString(1, pedido.producto().toString());
            registro.setString(2, pedido.monto().toPlainString());
            registro.setString(3, pedido.descuento().toPlainString());
            registro.setString(4, pedido.total().toPlainString());
            // Aquí se escribe la fila. Si falla, la ventana recibe la excepción.
            registro.executeUpdate();
        }
    }
}
