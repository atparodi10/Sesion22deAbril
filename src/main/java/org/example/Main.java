package org.example;

import java.util.ArrayList;
import java.util.List;
import org.example.modelo.Producto;
import org.example.servicios.ProductoServicio;

import javax.swing.*;


public class Main {
    public static void main(String[] args) {
        ProductoServicio productos = new ProductoServicio();
        /*
        productos.agregar_prodcuto("cafe", 160, 2);
        productos.agregar_prodcuto("pan", 65, 5);

        System.out.println("FACTUTA");
        System.out.println(productos.getProductos());
        System.out.println("Monto total: " + productos.getMonto());*/

        String menu = "Juagar coffe \n1. Agregar \n2. Ver \n3. Salir \nOpcion: ";
        String nombre, precio, cantidad, opcion = "0";
        do {
            opcion = JOptionPane.showInputDialog(null, menu);
            switch (opcion) {
                case "1"->{
                    nombre =  JOptionPane.showInputDialog(null, "Ingresa el nombre del producto");
                    precio = JOptionPane.showInputDialog(null, "Ingresa el precio del producto");
                    cantidad = JOptionPane.showInputDialog(null, "Ingresa el cantidad del producto");

                    productos.agregar_producto(nombre, Double.parseDouble(precio), Integer.parseInt(cantidad));
                }

                case "2"->{
                    JOptionPane.showMessageDialog(null, productos.getFacatura());
                }

                case "3"->{
                    JOptionPane.showMessageDialog(null, "Saliendo del programa");
                    System.exit(0);
                }

                default -> {
                    JOptionPane.showMessageDialog(null, "Opcion incorrecta");
                }
            }
        }while(!opcion.equals("3"));






    }
}