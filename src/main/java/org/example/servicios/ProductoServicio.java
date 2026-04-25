package org.example.servicios;

import org.example.interfaces.ProductoInterface;
import org.example.modelo.Producto;
import java.util.ArrayList;
import java.util.List;

public class ProductoServicio implements ProductoInterface {
    private List<Producto> listaProductos = new ArrayList<>();

    @Override
    public void agregarProducto(String nombre, double precio, int cantidad) {
        listaProductos.add(new Producto(nombre, cantidad, precio));
    }

    @Override
    public List<Producto> getProductos() {
        return listaProductos;
    }

    @Override
    public boolean eliminarProducto(String nombre) {
        return listaProductos.removeIf(p -> p.getNombre().equalsIgnoreCase(nombre));
    }

    @Override
    public boolean editarProducto(String nombre, double precio, int cantidad) {
        for (Producto p : listaProductos) {
            if (p.getNombre().equalsIgnoreCase(nombre)) {
                p.setPrecio(precio);
                p.setCantidad(cantidad);
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean buscarProducto(String nombre, int cantidad, double precio) {
        return listaProductos.contains(new Producto(nombre, cantidad, precio));
    }

    // Método adicional usado en tu Main
    public String buscarProducto(String nombre) {
        for (Producto p : listaProductos) {
            if (p.getNombre().equalsIgnoreCase(nombre)) return p.toString();
        }
        return "Producto no encontrado.";
    }

    public String getFactura() {
        if (listaProductos.isEmpty()) return "No hay productos.";
        StringBuilder sb = new StringBuilder("--- Factura ---\n");
        for (Producto p : listaProductos) {
            sb.append(p.getNombre()).append(" x").append(p.getCantidad())
                    .append(" - $").append(p.getPrecio()).append("\n");
        }
        return sb.toString();
    }

    public double getMonto() {
        return listaProductos.stream().mapToDouble(p -> p.getPrecio() * p.getCantidad()).sum();
    }
}