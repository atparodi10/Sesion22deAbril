package org.example.servicios;

import org.example.interfaces.ProductoInterface;
import org.example.modelo.Producto;

import java.util.ArrayList;
import java.util.List;

public class ProductoServicio implements ProductoInterface {

    private List<Producto> productos;

    public ProductoServicio() {
        this.productos = new ArrayList<>();
    }

    @Override
    public void agregar_producto(String nombre, double precio, int cantidad) {
        this.productos.add(new Producto(nombre, cantidad, precio));

    }


    @Override
    public List<Producto> getProductos() {
        return productos;
    }

    public double getMonto()
    {
        double total = 0, monto = 0;
        for (Producto producto : productos) {
            total = producto.getCantidad() * producto.getPrecio();
            monto += total;
        }
        return monto;
    }

    public StringBuilder getFacatura()
    {
        StringBuilder factura = new StringBuilder();

        factura.append("Factura");
        factura.append("\n");
        for (Producto producto : productos) {
            factura.append(producto.getNombre());
            factura.append(" | ");
            factura.append(producto.getPrecio());
            factura.append(" | ");
            factura.append(producto.getCantidad());
            factura.append(" | ");
            factura.append(producto.getPrecio() * producto.getCantidad());
            factura.append(" | ");
        }
        factura.append(this.getMonto());
        return factura;
    }
}
