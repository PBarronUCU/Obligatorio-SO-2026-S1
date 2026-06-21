package com.example;
import java.util.concurrent.locks.ReentrantLock;


import java.time.Duration;
import java.util.*;
public class Scheduler {
    private static Scheduler instancia;
    private boolean terminaronGeneradores = false;
    private Duration tiempoCafetera = Duration.ZERO;
    private Duration esperaSistema = Duration.ZERO;
    private Duration umbralEsperaCola = Duration.ofSeconds(60);
    private Duration esperaTotal = Duration.ZERO;
    private int contadorUmbral = 0;
    private int cantidadPedidosProfe=0;
    private Duration esperaProfe = Duration.ZERO;
    

    private Queue<Pedido> prioridadCola= new PriorityQueue<>(31);
    public  ReentrantLock cafetera =new ReentrantLock();
    public  ReentrantLock llaveArchivo = new ReentrantLock();
    public  ReentrantLock accesoCola =new ReentrantLock();
    public  ReentrantLock cajaRegistradora = new ReentrantLock();


    private Scheduler(){

    };

    public static Scheduler getInstancia(){
        if(instancia == null){
            instancia = new Scheduler();
        }
        return instancia;
    }    

    public  void agregarPedido(Pedido pedido){
        accesoCola.lock();
        try{
        prioridadCola.add(pedido);
        }finally{
            accesoCola.unlock();
        }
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
        accesoCola.lock();
        try{
        prioridadCola.clear();
        for (Pedido p : pedidos) {
            prioridadCola.add(p);
        }
        } finally{
        accesoCola.unlock();
        }
    }

    public  void printearCola(){
        for (Pedido pedido : prioridadCola) {
            System.out.println(pedido.cliente.getId());
        }
    }

    public boolean colaVacia(){
        return prioridadCola.isEmpty();
    }

    public void marcarGeneradoresTerminados(){
        accesoCola.lock();
        try {
            terminaronGeneradores= true;
        } finally {
            accesoCola.unlock();
        }     
    }

    public boolean getTerminaronGeneradores(){
        accesoCola.lock();
        try {
            return terminaronGeneradores;
        } finally {
            accesoCola.unlock();
        }        
    }

    public Duration getTiempoCafetera() {
        return tiempoCafetera;
    }    
    public void setTiempoCafetera(Duration tiempoCafetera) {
        this.tiempoCafetera = tiempoCafetera;
    }    

    public Duration getEsperaSistema(){
        return esperaSistema;
    }
    public void setEsperaSistema(Duration esperaSistema){
        this.esperaSistema = esperaSistema;
    }

    public Duration getEsperaTotal() {
        return esperaTotal;
    }

    public void setEsperaTotal(Duration esperaTotal) {
        this.esperaTotal = esperaTotal;
    }

    public int getCantidadPedidosProfe() {
        return cantidadPedidosProfe;
    }

    public void setCantidadPedidosProfe(int cantidadPedidosProfe) {
        this.cantidadPedidosProfe = cantidadPedidosProfe;
    }

    public Duration getEsperaProfe() {
        return esperaProfe;
    }

    public void setEsperaProfe(Duration esperaProfe) {
        this.esperaProfe = esperaProfe;
    }

    public void compararUmbral(Duration esperaColaPedido){
        int comparacion;
        comparacion = umbralEsperaCola.compareTo(esperaColaPedido);
        if (comparacion<=0){
            this.contadorUmbral++;
        }
    }

    public int getContadorUmbral() {
        return contadorUmbral;
    }
}
