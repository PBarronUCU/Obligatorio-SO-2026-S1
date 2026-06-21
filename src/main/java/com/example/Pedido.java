package com.example;
import java.time.LocalDateTime;
import java.util.*;
import com.example.Fuentes.FuentesEnum;

public class Pedido implements Comparable<Pedido>{

    Cliente cliente;
    public List<Producto> listaProducto;
    public int tiempoPreparacion;
    public FuentesEnum viaFuentePedido;
    public int espera=0;
    public LocalDateTime tiempoEntraCola;
    public LocalDateTime tiempoSaleCola;
    public LocalDateTime tiempoEntrega;

    public Pedido(Cliente cliente, FuentesEnum viaFuentePedido, List<Producto> listaProducto) {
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
        int rol=0;
        int prioridad=0;
        int bonuscafe=0;
        if(cliente.getRol()==RolCliente.Profesor){
            rol = 1;
        }
        if(tieneSoloCafe()){
            bonuscafe = 1000000000;
        }
        //TEMPORAL, COPIE LO DEL PROFE
        prioridad = rol + cliente.getFidelidad() + bonuscafe + (espera*2);
        return prioridad;
    }

    @Override
    public int compareTo(Pedido otro) {
        return Integer.compare(otro.calcularPrioridad(), this.calcularPrioridad());
    }

    private boolean tieneSoloCafe(){
        if(listaProducto.isEmpty()){
            return false;
        }
        for(Producto producto : listaProducto){
            if(!producto.getRequiereCafetera()){
                return false;
            }
        }
        return true;
    }

    public boolean requiereCafetera(){
        for(Producto producto : listaProducto){
            if(producto.getRequiereCafetera()){
                return true;
            }
        }
        return false;        
    }

    public int tiempoCafetera(){
        int resultado = 0;
        for(Producto producto : listaProducto){
            if(producto.getRequiereCafetera()){
                resultado+= producto.getTiempoPreparacion();
            }
        }    
        return resultado;    
    }

    public String listadoProductos(){
        StringBuffer sb = new StringBuffer("{");
        for (Producto p : listaProducto) {
            sb.append(" ");
            sb.append(p.getNombre());
        }
        sb.append(" }");
        return sb.toString();
    }
}
