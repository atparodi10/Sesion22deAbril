package org.example.servicios;

import org.example.interfaces.ProductoInterface;
import org.example.modelo.Producto;

import java.util.ArrayList;
import java.util.List;

public class ProdcutoServicio implements ProductoInterface {

    private List<Producto> productos;

    public ProdcutoServicio() {
        this.productos = new ArrayList<>();
    }

    @Override
    public void agregar_prodcuto(String nombre, double precio, int cantidad) {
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
}
