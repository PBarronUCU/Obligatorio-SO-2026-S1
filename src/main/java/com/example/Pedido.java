package com.example;
import java.util.*;
public class Pedido implements Comparable<Pedido>{

    Cliente cliente;
    public List<Producto> listaProducto;
    public int tiempoPreparacion;
    public IFuentePedido viaFuentePedido;
    public int envejecimiento=0;

    public Pedido(Cliente cliente, IFuentePedido viaFuentePedido, List<Producto> listaProducto) {
        this.cliente = cliente;
        this.listaProducto = listaProducto;
        this.viaFuentePedido = viaFuentePedido;
    }

    public int obtenerTiempoTotal(){
        for(Producto p : listaProducto){
            tiempoPreparacion+= p.getTiempoPreparacion();
        }
        return tiempoPreparacion;
    }

    public int calcularPrioridad(){
        return 4;
    }

    @Override
    public int compareTo(Pedido otro) {
        return Integer.compare(otro.calcularPrioridad(), this.calcularPrioridad());
    }


}
