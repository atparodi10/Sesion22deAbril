package org.example;

import java.util.ArrayList;
import java.util.List;
import org.example.modelo.Producto;
import org.example.servicios.ProdcutoServicio;


public class Main {
    public static void main(String[] args) {
        ProdcutoServicio productos = new ProdcutoServicio();

        productos.agregar_prodcuto("cafe", 160, 2);
        productos.agregar_prodcuto("pan", 65, 5);

        System.out.println("FACTUTA");
        System.out.println(productos.getProductos());
        System.out.println("Monto total: " + productos.getMonto());






    }
}