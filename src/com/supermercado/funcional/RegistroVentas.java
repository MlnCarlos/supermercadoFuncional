package com.supermercado.funcional;

import java.time.LocalDate;
import java.time.temporal.WeekFields;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;

public class RegistroVentas {

    private final List<Venta> ventas = new ArrayList<>();

    public void registrarVenta(Venta venta, RegistrarVenta manejador) {
        manejador.registrar(venta);
        ventas.add(venta);
    }
   
    public List<Venta> getVentas() {
        return ventas;
    }

    public double calcularTotalVenta(Venta v) {
        return v.getCantidad() * v.getTotalVenta();
    }

    public int productoMasVendido() {
        return ventas.stream()
                .collect(java.util.stream.Collectors.groupingBy(
                        Venta::getIdProducto,
                        java.util.stream.Collectors.summingInt(Venta::getCantidad)
                ))
                .entrySet()
                .stream()
                .max(Comparator.comparingInt(e -> e.getValue()))
                .map(e -> e.getKey())
                .orElse(-1);
    }

    public int productoMenosVendido() {
        return ventas.stream()
                .collect(java.util.stream.Collectors.groupingBy(
                        Venta::getIdProducto,
                        java.util.stream.Collectors.summingInt(Venta::getCantidad)
                ))
                .entrySet()
                .stream()
                .min(Comparator.comparingInt(e -> e.getValue()))
                .map(e -> e.getKey())
                .orElse(-1);
    }

    public double promedioSemanal() {
        WeekFields weekFields = WeekFields.of(Locale.getDefault());

        return ventas.stream()
                .collect(java.util.stream.Collectors.groupingBy(
                        v -> v.getFecha().get(weekFields.weekOfWeekBasedYear()),
                        java.util.stream.Collectors.counting()
                ))
                .values()
                .stream()
                .mapToLong(v -> v)
                .average()
                .orElse(0);
    }

    public double promedioMensual() {
        return ventas.stream()
                .collect(java.util.stream.Collectors.groupingBy(
                        v -> v.getFecha().getMonthValue(),
                        java.util.stream.Collectors.counting()
                ))
                .values()
                .stream()
                .mapToLong(v -> v)
                .average()
                .orElse(0);
    }

    public double promedioAnual() {
        return ventas.stream()
                .collect(java.util.stream.Collectors.groupingBy(
                        v -> v.getFecha().getYear(),
                        java.util.stream.Collectors.counting()
                ))
                .values()
                .stream()
                .mapToLong(v -> v)
                .average()
                .orElse(0);
    }
}
