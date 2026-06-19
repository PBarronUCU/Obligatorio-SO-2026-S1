package com.example;
import java.util.concurrent.locks.ReentrantLock;
import java.util.*;
public class Scheduler {
    private static Scheduler instancia;
    public  ReentrantLock cafetera =new ReentrantLock();
    public  ReentrantLock cajaRegistradora = new ReentrantLock();
    private  Queue<Pedido> prioridadCola= new PriorityQueue<>(31);

    private Scheduler(){

    };

    public static Scheduler getInstancia(){
        if(instancia == null){
            instancia = new Scheduler();
        }
        return instancia;
    }    

    public  void agregarPedido(Pedido pedido){
        prioridadCola.add(pedido);
    }
    
    public  Pedido devolverPrimero(){
        Pedido resultado = prioridadCola.poll();
        for (Pedido pedido : prioridadCola) {
            pedido.espera++;
        }
        recalcularYOrdenar();
        return resultado;
    }

    private  void recalcularYOrdenar() {
        List<Pedido> pedidos = new ArrayList<>(prioridadCola);
        prioridadCola.clear();

        for (Pedido p : pedidos) {
            prioridadCola.add(p);
        }
    }

    public  void printearCola(){
        for (Pedido pedido : prioridadCola) {
            System.out.println(pedido.cliente.getId());
        }
    }
}
