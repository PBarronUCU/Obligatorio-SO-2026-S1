package com.example;

public class Cliente {
    private int id ;


    private RolCliente rol;
    private int fidelidad =0;

    public Cliente(int id, RolCliente rol) {
        this.id = id;
        this.rol = rol;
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
}
