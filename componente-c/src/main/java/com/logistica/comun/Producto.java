package com.logistica.comun;

import java.math.BigDecimal;

public class Producto {

    private String nombre;
    private int cantidad;
    private BigDecimal precioUnitario;

    public Producto(String nombre, int cantidad, BigDecimal precioUnitario) {
        this.nombre = nombre;
        this.cantidad = cantidad;
        this.precioUnitario = precioUnitario;
    }

    public String getNombre() {
        return nombre;
    }

    public int getCantidad() {
        return cantidad;
    }

    public BigDecimal getPrecioUnitario() {
        return precioUnitario;
    }
}
