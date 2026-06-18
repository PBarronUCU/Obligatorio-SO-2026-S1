package com.example;
import java.util.concurrent.locks.ReentrantLock;
import java.util.*;
public class Scheduler {

    public static ReentrantLock cafetera =new ReentrantLock();
    public static ReentrantLock cajaRegistradora = new ReentrantLock();
    private static Queue<Pedido> prioridadCola= new PriorityQueue<>(31);

    public static void agregarPedido(Pedido pedido){
        prioridadCola.add(pedido);
    }
    
    public static Pedido devolverPrimero(){
        Pedido resultado = prioridadCola.poll();
        for (Pedido pedido : prioridadCola) {
            pedido.espera++;
        }
        recalcularYOrdenar();
        return resultado;
    }

    private static void recalcularYOrdenar() {
        List<Pedido> pedidos = new ArrayList<>(prioridadCola);
        prioridadCola.clear();

        for (Pedido p : pedidos) {
            prioridadCola.add(p);
        }
    }

    public static void printearCola(){
        for (Pedido pedido : prioridadCola) {
            System.out.println(pedido.cliente.getId());
        }
    }
}
