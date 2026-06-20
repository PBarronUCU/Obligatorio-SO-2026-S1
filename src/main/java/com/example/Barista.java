package com.example;

import java.io.FileWriter;
import java.io.IOException;
import java.time.Duration;
import java.time.LocalDateTime;

import com.example.Fuentes.FuentesEnum;

public class Barista implements Runnable{


    @Override
    public void run() {
        Scheduler scheduler = Scheduler.getInstancia();
        while (!scheduler.getTerminaronGeneradores() || !scheduler.colaVacia())  {
            scheduler.accesoCola.lock();
            Pedido pedido;
            try{
            pedido =scheduler.devolverPrimero();
            }finally{
            scheduler.accesoCola.unlock();
            }
            if(pedido!=null){
                pedido.tiempoSaleSistema = LocalDateTime.now();
                if(pedido.requiereCafetera()){
                    scheduler.cafetera.lock();
                    try {
                        LocalDateTime inicio = LocalDateTime.now();
                        Thread.sleep(pedido.tiempoCafetera()*1000);
                        LocalDateTime fin = LocalDateTime.now();
                        Duration dif = Duration.between(inicio, fin);
                        scheduler.setTiempoCafetera(scheduler.getTiempoCafetera().plus(dif));
                    } catch (InterruptedException e) {
                    } finally{
                    scheduler.cafetera.unlock();
                    }
                }
                try {
                    Thread.sleep((pedido.obtenerTiempoTotal()-pedido.tiempoCafetera())*1000);
                } catch (InterruptedException e) {
                }
                if(pedido.viaFuentePedido==FuentesEnum.Mostrador || pedido.viaFuentePedido==FuentesEnum.Totem ){
                    try {
                        Thread.sleep(5000);
                    } catch (InterruptedException e) {
                    }
                }
                Duration esperaPedido = Duration.between(pedido.tiempoEntraSistema, pedido.tiempoSaleSistema);
                scheduler.setEsperaSistema(scheduler.getEsperaSistema().plus(esperaPedido));
                long mili = esperaPedido.toMillis();
                System.out.println("Pedido entregado, Espera en miliseg= "+ mili);          
                scheduler.llaveArchivo.lock();
                try{
                    FileWriter fw = new FileWriter("src/main/resources/metricaSimRandom.txt", true);
                    fw.write("Pedido de " + pedido.cliente.getNombre().toUpperCase()
                    + " Rol: " + pedido.cliente.getRol().toString().toUpperCase()
                    + " espera salida sistema= " + mili +" miliseg "
                    + pedido.listadoProductos()
                    + System.lineSeparator());
                    fw.close();                    
                }catch (IOException e){
                    System.out.println(e.getMessage());
                }finally{
                    scheduler.llaveArchivo.unlock();
                }  
            }
        }
    }
}
