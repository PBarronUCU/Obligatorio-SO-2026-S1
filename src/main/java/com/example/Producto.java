package com.example;

public class Producto {
    public String nombreProducto;
    private int tiempoPreparacion;

    public Producto(String nombreProducto, int tiempoPreparacion) {
        this.nombreProducto = nombreProducto;
        this.tiempoPreparacion = tiempoPreparacion;
    }

    public int getTiempoPreparacion() {
        return tiempoPreparacion;
    }
    
}
