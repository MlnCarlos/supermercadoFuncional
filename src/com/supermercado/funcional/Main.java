package com.supermercado.funcional;

import java.time.LocalDate;
import java.util.Scanner;

public class Main {

    private static final Inventario inventario = new Inventario();
    private static final RegistroVentas registro = new RegistroVentas();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("=== SUPERMERCADO FUNCIONAL ===");
        menu();
    }

    public static void menu() {
        System.out.println("\nSeleccione una opción:");
        System.out.println("1. Registrar venta");
        System.out.println("2. Cargar producto nuevo");
        System.out.println("3. Actualizar producto");
        System.out.println("4. Consultar producto");
        System.out.println("5. Mostrar productos sin stock");
        System.out.println("6. Producto más vendido");
        System.out.println("7. Producto menos vendido");
        System.out.println("8. Promedios (semanal, mensual, anual)");
        System.out.println("9. Salir");

        System.out.print(">>> ");
        int opcion = scanner.nextInt();
        scanner.nextLine();

        switch (opcion) {
            case 1 ->
                registrarVenta();
            case 2 ->
                cargarProducto();
            case 3 ->
                actualizarProducto();
            case 4 ->
                consultarProducto();
            case 5 ->
                mostrarSinStock();
            case 6 ->
                mostrarMasVendido();
            case 7 ->
                mostrarMenosVendido();
            case 8 ->
                mostrarPromedios();
            case 9 ->
                salir();
            default ->
                System.out.println("Opción inválida.");
        }

        menu();
    }

    // ----------------------------
    // OPCIÓN 1 ? Registrar venta
    // ----------------------------
    private static void registrarVenta() {
        System.out.print("Ingrese ID del producto: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        Producto producto = inventario.getProductoById(id);

        if (producto == null) {
            System.out.println("Producto NO encontrado.");
            return;
        }

        System.out.print("Cantidad a vender: ");
        int cantidad = scanner.nextInt();
        scanner.nextLine();

        if (!inventario.descontarStock(id, cantidad)) {
            System.out.println("Stock insuficiente.");
            return;
        }

        double total = producto.getPrecio() * cantidad;

        Venta venta = new Venta(
                "VEN" + System.currentTimeMillis(),
                id,
                LocalDate.now(),
                cantidad,
                total
        );

        registro.registrarVenta(venta, v
                -> System.out.println("Venta registrada con código: " + v.getCodigo())
        );

        System.out.println("Total de la venta: $" + total);
    }

    private static void cargarProducto() {
        System.out.print("ID del producto: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Nombre: ");
        String nombre = scanner.nextLine();

        System.out.print("Precio: ");
        double precio = scanner.nextDouble();
        scanner.nextLine();

        System.out.print("Descripción: ");
        String desc = scanner.nextLine();

        System.out.print("Cantidad disponible: ");
        int cant = scanner.nextInt();
        scanner.nextLine();

        inventario.cargarProducto(new Producto(id, nombre, precio, desc, cant));

        System.out.println("Producto cargado.");
    }

    private static void actualizarProducto() {
        System.out.print("ID del producto a actualizar: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        Producto producto = inventario.getProductoById(id);

        if (producto == null) {
            System.out.println("Producto NO encontrado.");
            return;
        }

        System.out.print("Nuevo nombre: ");
        String nombre = scanner.nextLine();

        System.out.print("Nuevo precio: ");
        double precio = scanner.nextDouble();
        scanner.nextLine();

        System.out.print("Nueva descripción: ");
        String desc = scanner.nextLine();

        System.out.print("Nueva cantidad: ");
        int cant = scanner.nextInt();
        scanner.nextLine();

        inventario.actualizarProducto(id, p -> {
            p.setNombre(nombre);
            p.setPrecio(precio);
            p.setDescripcion(desc);
            p.setCantidadDisponible(cant);
        });

        System.out.println("Producto actualizado.");
    }

    private static void consultarProducto() {
        System.out.print("ID del producto a consultar: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        // CORREGIDO: getProductoById ya devuelve Producto, NO Optional
        Producto p = inventario.consultarProducto(id, inventario::getProductoById);

        if (p == null) {
            System.out.println("Producto no existe.");
        } else {
            System.out.println("ID: " + p.getId());
            System.out.println("Nombre: " + p.getNombre());
            System.out.println("Precio: $" + p.getPrecio());
            System.out.println("Descripción: " + p.getDescripcion());
            System.out.println("Cantidad disponible: " + p.getCantidadDisponible());
        }
    }

    private static void mostrarSinStock() {
        System.out.println("Productos SIN stock:");
        inventario.productosSinStock().forEach(p
                -> System.out.println(p.getNombre() + " -- Cantidad: " + p.getCantidadDisponible())
        );
    }

    private static void mostrarMasVendido() {
        int id = registro.productoMasVendido();

        if (id == -1) {
            System.out.println("Aún no hay ventas.");
            return;
        }

        Producto p = inventario.getProductoById(id);

        if (p != null) {
            System.out.println("Más vendido: " + p.getNombre() + " ? $" + p.getPrecio());
        }
    }

    private static void mostrarMenosVendido() {
        int id = registro.productoMenosVendido();

        if (id == -1) {
            System.out.println("Aún no hay ventas.");
            return;
        }

        Producto p = inventario.getProductoById(id);

        if (p != null) {
            System.out.println("Menos vendido: " + p.getNombre() + " ? $" + p.getPrecio());
        }
    }

    private static void mostrarPromedios() {
        System.out.println("Promedio semanal: " + registro.promedioSemanal());
        System.out.println("Promedio mensual: " + registro.promedioMensual());
        System.out.println("Promedio anual: " + registro.promedioAnual());
    }

    private static void salir() {
        System.out.println("Gracias por usar el sistema. ¡Hasta pronto!");
        System.exit(0);
    }
}
