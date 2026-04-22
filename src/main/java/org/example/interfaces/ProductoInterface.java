package org.example.interfaces;

import org.example.modelo.Producto;
import java.util.List;

public interface ProductoInterface {
    public void agregar_producto(String nombre, double precio, int cantidad);

    public List<Producto> getProductos();
}
