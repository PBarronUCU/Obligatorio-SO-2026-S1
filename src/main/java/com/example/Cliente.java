package com.example;

public class Cliente {
    private int id ;
    private RolCliente rol;
    private int fidelidad =0;
    private String nombre;

    public Cliente(int id, RolCliente rol, String nombre) {
        this.id = id;
        this.rol = rol;
        this.nombre = nombre;
    }

    public void aumentarFidelidad(){
        fidelidad++;
    }
    
    public RolCliente getRol() {
        return rol;
    }

    public int getFidelidad() {
        return fidelidad;
    }

    public int getId() {
        return id;
    }

    public String getNombre(){
        return nombre;
    }
}
