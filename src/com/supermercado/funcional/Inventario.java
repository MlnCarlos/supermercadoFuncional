package com.supermercado.funcional;

import java.util.ArrayList;
import java.util.List;

public class Inventario {

    private final List<Producto> productos = new ArrayList<>();

    public void cargarProducto(Producto p) {
        productos.add(p);
    }

    public void actualizarProducto(int id, ActualizarProducto accion) {
        productos.stream()
                .filter(p -> p.getId() == id)
                .findFirst()
                .ifPresent(accion::actualizar);
    }

    public Producto consultarProducto(int id, ConsultarProducto consulta) {
        return consulta.consultar(id);
    }

    public Producto getProductoById(int id) {
        return productos.stream()
                .filter(p -> p.getId() == id)
                .findFirst()
                .orElse(null);
    }

    public boolean descontarStock(int idProducto, int cantidad) {
        Producto p = getProductoById(idProducto);

        if (p != null && p.getCantidadDisponible() >= cantidad) {
            p.setCantidadDisponible(p.getCantidadDisponible() - cantidad);
            return true;
        }
        return false;
    }

    public List<Producto> getProductos() {
        return productos;
    }

    public List<Producto> productosSinStock() {
        return productos.stream()
                .filter(p -> p.getCantidadDisponible() == 0)
                .toList();
    }
}
