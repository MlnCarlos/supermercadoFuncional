package com.supermercado.funcional;

@FunctionalInterface
public interface ConsultarProducto {
    Producto consultar(int idProducto);
}
