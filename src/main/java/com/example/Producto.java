package com.example;

public class Producto {
    private String nombreProducto;
    private int tiempoPreparacion; //En segundos
    private boolean requiereCafetera;

    public Producto(String nombreProducto, int tiempoPreparacion,boolean cafetra) {
        this.nombreProducto = nombreProducto;
        this.tiempoPreparacion = tiempoPreparacion;
        this.requiereCafetera = cafetra;
    }

    public String getNombreProducto() {
        return nombreProducto;
    }

    public int getTiempoPreparacion() {
        return tiempoPreparacion;
    }
    
    public boolean getRequiereCafetera() {
        return requiereCafetera;
    }

}
