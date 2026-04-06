import Modelo.Producto;
import Servicio.Carrito;

public class Main {
    public static void main(String[] args) {
        // 1. CREACIÓN DE DATOS (Capa de Modelo)
        // Creamos los productos con su nombre, precio y stock inicial
        Producto p1 = new Producto("Harina", 3000, 10);
        Producto p2 = new Producto("Pansito", 2500, 20);
        Producto p3 = new Producto("Huevos", 12000, 5);

        // 2. INICIALIZACIÓN DEL SERVICIO (Capa de Servicio)
        // El carrito es el encargado de gestionar la lista de compras
        Carrito carrito = new Carrito();

        // 3. OPERACIONES DEL CARRITO
        System.out.println("--- INICIANDO COMPRA ---");
        carrito.agregarProducto(p1);
        carrito.agregarProducto(p2);
        carrito.agregarProducto(p3);

        // 4. MOSTRAR RESULTADOS
        // Listamos lo que hay en el carrito y calculamos el total
        carrito.listarProductos();
        System.out.println("\n>>> TOTAL A PAGAR: $" + carrito.sumarTotal());

        // 5. PRUEBA DE LÓGICA DE NEGOCIO (Ventas y Stock)
        System.out.println("\n--- PROCESANDO SALIDAS DE BODEGA ---");
        p1.vender(3);   // Debería funcionar (quedan 7)
        p3.vender(10);  // Debería dar error (solo hay 5)
        p2.vender(0);   // Debería dar error (cantidad inválida)

        // 6. VERIFICACIÓN FINAL DE STOCK
        System.out.println("\n--- ESTADO FINAL DEL INVENTARIO ---");
        System.out.println(p1.getNombre() + " - Stock restante: " + p1.getCantidadStock());
        System.out.println(p2.getNombre() + " - Stock restante: " + p2.getCantidadStock());
        System.out.println(p3.getNombre() + " - Stock restante: " + p3.getCantidadStock());
    }
}