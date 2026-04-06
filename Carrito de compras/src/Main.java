package com.ecommerce;

public class App {
    public static void main(String[] args) {
        // Inventario disponible
        Producto p1 = new Producto("Zapatos", 50.0, 10);
        Producto p2 = new Producto("Camiseta", 20.0, 5);

        Carrito miCarrito = new Carrito();

        // Operaciones
        miCarrito.agregar(p1, 2); // 2 pares de zapatos
        miCarrito.agregar(p2, 1); // 1 camiseta
        miCarrito.agregar(p2, 10); // Intento fallido (solo hay 5)

        // Resultado
        miCarrito.mostrarTotal();

        // Estado final de bodega
        System.out.println("STOCK FINAL:");
        p1.mostrarInfo();
        p2.mostrarInfo();
    }
}
