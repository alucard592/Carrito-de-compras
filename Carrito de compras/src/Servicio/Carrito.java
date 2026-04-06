package Modelo;

/**
 * Clase que representa la entidad Producto.
 * Esta clase pertenece a la capa de Modelo (Datos).
 */
public class Producto {
    // Atributos privados para cumplir con el encapsulamiento
    private final String nombre;
    private final double precio;
    private int cantidadStock;

    /**
     * Constructor para inicializar un producto.
     */
    public Producto(String nombre, double precio, int cantidadStock) {
        this.nombre = nombre;
        this.precio = precio;
        this.cantidadStock = cantidadStock;
    }

    // --- MÉTODOS GETTER (Para obtener información) ---

    public String getNombre() {
        return nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public int getCantidadStock() {
        return cantidadStock;
    }

    // --- LÓGICA DE NEGOCIO ---

    /**
     * Método vender: Realiza la disminución del stock físico.
     * @param cantidad Unidades que se desean retirar del inventario.
     */
    public void vender(int cantidad) {
        if (cantidad < 1) {
            System.out.println("❌ Error: La cantidad a vender debe ser mayor a 0.");
        } else if (cantidad > cantidadStock) {
            System.out.println("❌ Error: No hay suficiente stock de '" + nombre +
                    "'. Disponible: " + cantidadStock);
        } else {
            this.cantidadStock -= cantidad;
            System.out.println("✅ Venta exitosa: Se descontaron " + cantidad +
                    " unidades de " + nombre + ".");
        }
    }
}