package com.example;
import java.util.concurrent.locks.ReentrantLock;
import java.util.*;
public class Scheduler {

    public static ReentrantLock cafetera =new ReentrantLock();
    public static ReentrantLock cajaRegistradora = new ReentrantLock();
    public static Queue<Pedido> prioridadCola= new PriorityQueue<>();

    public void agregarPedido(Pedido pedido){
        prioridadCola.offer(pedido);
    }
    
    public Pedido devolverPrimero(){
        return prioridadCola.poll();
    }
}
