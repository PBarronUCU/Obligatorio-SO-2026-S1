package com.example;

import com.example.Fuentes.FuentesEnum;

public class Barista implements Runnable{


    @Override
    public void run() {
        Scheduler scheduler = Scheduler.getInstancia();
        while (!scheduler.getTerminaronGeneradores() || !scheduler.colaVacia())  {
            scheduler.accesoCola.lock();
            Pedido pedido =scheduler.devolverPrimero();
            scheduler.accesoCola.unlock();
            if(pedido!=null){
                if(pedido.requiereCafetera()){
                    scheduler.cafetera.lock();
                    try {
                        Thread.sleep(pedido.tiempoCafetera()*1000);
                    } catch (InterruptedException e) {
                    }
                    scheduler.cafetera.unlock();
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
                System.out.println("Pedido entregado");                
            }
        }
    }
}
