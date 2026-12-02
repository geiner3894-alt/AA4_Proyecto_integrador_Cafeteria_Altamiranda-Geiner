# Proyecto integrador: descuentos en pedidos de cafetería

**Autor:** Geiner Altamiranda  
**Asignatura:** Programación Orientada a Objetos II  

Desarrollé una aplicación de escritorio en Java para calcular cuánto debe pagar un cliente por un pedido de cafetería. En la ventana se puede elegir un café o un sándwich, escribir el monto del pedido y consultar el descuento. Cada pedido válido queda guardado en una base de datos SQLite.

## ¿Cuándo se aplica el descuento?

El pedido recibe un descuento del 15 % cuando su monto supera 10. Si el monto es exactamente 10 o está por debajo de ese valor, el cliente paga el precio completo. La misma regla se aplica a las comidas y a las bebidas.

| Monto del pedido | Descuento | Total por pagar |
|---:|---:|---:|
| 8,00 | 0,00 | 8,00 |
| 10,00 | 0,00 | 10,00 |
| 20,00 | 3,00 | 17,00 |

## ¿Cómo está organizado el proyecto?

- `src/Producto.java`, `src/Bebida.java` y `src/Comida.java` representan los productos. Las bebidas y las comidas comparten un nombre y cada una define su categoría.
- `src/Pedido.java` valida el monto ingresado y calcula el total por pagar.
- `src/ReglaDescuento.java` define la operación que recibe el monto y devuelve el descuento. En `src/Cafeteria.java` implementé esa operación con una expresión lambda. Esa clase también inicia la aplicación.
- `src/VentanaPedidos.java` contiene el formulario de Swing y la acción del botón **Calcular Descuento**.
- `src/RegistroPedidos.java` crea la tabla y guarda los pedidos mediante JDBC. Utiliza `try-with-resources` para cerrar la conexión y las consultas al terminar.
- `lib/` contiene el controlador JDBC de SQLite que necesita la aplicación.

## Cómo ejecutar el programa en Windows

Utilicé Visual Studio Code y el JDK 21. Para ejecutar el proyecto:

1. Descarga el repositorio y extrae el ZIP.
2. En Visual Studio Code, selecciona **Archivo → Abrir carpeta** y elige la carpeta donde aparecen juntas `src` y `lib`.
3. Selecciona **Terminal → Nueva terminal**.
4. Compila los archivos Java con este comando:

   ```text
   javac -encoding UTF-8 -d bin src/*.java
   ```

5. Cuando termine la compilación, abre la aplicación:

   ```text
   java -cp "bin;lib/*" Cafeteria
   ```

El primer comando genera los archivos compilados en `bin`. El segundo abre la ventana e incluye el controlador de `lib` para que Java pueda conectarse a SQLite. Al iniciar desde la carpeta del proyecto, la aplicación crea allí el archivo `cafeteria.db`.

## Prueba rápida

1. Selecciona **Comida - Sándwich**.
2. Escribe `20` en el campo del monto.
3. Pulsa **Calcular Descuento**. El descuento debe ser `3,00` y el total por pagar, `17,00`.
4. Cierra la ventana y vuelve a ejecutar el segundo comando desde la misma carpeta. El contador inicial debe incluir el pedido que acabas de guardar.

También puedes probar el límite con `10` y la validación con `abc`. Con `10` se conserva el precio completo. Con `abc` aparece un aviso y el pedido no se guarda.
