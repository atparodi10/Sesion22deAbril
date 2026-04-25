package org.example;

import org.example.servicios.ProductoServicio; // Corregido el nombre
import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        // Corregido: El nombre de la clase debe coincidir con el archivo creado
        ProductoServicio productos = new ProductoServicio();

        String menu = "Jaguar Coffee \n1. Agregar \n2. Ver\n3. Buscar producto \n4. Buscar por nombre \n5. Eliminar \n6. Editar \n7. Salir\nOpcion: ";
        String nombre, precio, cantidad, opcion;

        do {
            opcion = JOptionPane.showInputDialog(null, menu);

            // Validar si el usuario cerró la ventana o canceló
            if (opcion == null || opcion.equals("7")) break;

            switch (opcion) {
                case "1" -> {
                    nombre = JOptionPane.showInputDialog("Nombre:");
                    precio = JOptionPane.showInputDialog("Precio:");
                    cantidad = JOptionPane.showInputDialog("Cantidad:");
                    productos.agregarProducto(nombre, Double.parseDouble(precio), Integer.parseInt(cantidad));
                }
                case "2" -> JOptionPane.showMessageDialog(null, productos.getFactura());

                case "3" -> {
                    nombre = JOptionPane.showInputDialog("Nombre:");
                    cantidad = JOptionPane.showInputDialog("Cantidad:");
                    precio = JOptionPane.showInputDialog("Precio:");
                    boolean existe = productos.buscarProducto(nombre, Integer.parseInt(cantidad), Double.parseDouble(precio));
                    JOptionPane.showMessageDialog(null, existe ? "Producto encontrado" : "No existe");
                }
                case "4" -> {
                    nombre = JOptionPane.showInputDialog("Nombre:");
                    JOptionPane.showMessageDialog(null, productos.buscarProducto(nombre));
                }
                case "5" -> {
                    nombre = JOptionPane.showInputDialog("Nombre a eliminar:");
                    boolean eliminado = productos.eliminarProducto(nombre);
                    JOptionPane.showMessageDialog(null, eliminado ? "Eliminado" : "No encontrado");
                }
                case "6" -> {
                    nombre = JOptionPane.showInputDialog("Nombre del producto a editar:");
                    precio = JOptionPane.showInputDialog("Nuevo Precio:");
                    cantidad = JOptionPane.showInputDialog("Nueva Cantidad:");
                    productos.editarProducto(nombre, Double.parseDouble(precio), Integer.parseInt(cantidad));
                }
                default -> JOptionPane.showMessageDialog(null, "Opción inválida");
            }
        } while (true);

        // Resumen final en consola
        System.out.println("\n--- Resumen Final ---");
        productos.getProductos().forEach(System.out::println);
        System.out.println("Total a pagar: $" + productos.getMonto());
    }
}