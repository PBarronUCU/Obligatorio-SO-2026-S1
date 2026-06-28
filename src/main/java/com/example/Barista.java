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
                pedido.tiempoSaleCola = LocalDateTime.now();

                if(pedido.cliente.getRol()==RolCliente.Profesor){
                    scheduler.setCantidadPedidosProfe(scheduler.getCantidadPedidosProfe()+1);
                    
                }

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
                pedido.tiempoEntrega = LocalDateTime.now();
                //El tiempo de esperaSistema es el tiempo de un pedido entre que entra a la cola de prioridad
                //y sale de dicha cola. No tiene en cuenta el tiempo de preparacion del pedido por lo que es el mas adecuado
                //para observar como se comportan las prioridades.
                Duration esperaPedidoCola = Duration.between(pedido.tiempoEntraCola, pedido.tiempoSaleCola);
                scheduler.setEsperaSistema(scheduler.getEsperaSistema().plus(esperaPedidoCola));
                long mili = esperaPedidoCola.toMillis();
                scheduler.compararUmbral(esperaPedidoCola);

                Duration esperaColaProfe=Duration.ZERO;
                if(pedido.cliente.getRol()==RolCliente.Profesor){
                    esperaColaProfe= Duration.between(pedido.tiempoEntraCola, pedido.tiempoSaleCola);
                    scheduler.setEsperaProfe(scheduler.getEsperaProfe().plus(esperaColaProfe));
                    
                }
                //El tiempo de esperaTotal es el tiempo de un pedido entre que entra a la cola y se le entrega al cliente.
                //tiene en cuenta el tiempo de preparacion del pedido, por lo que no es del todo representativo de como
                //se comporta la prioridad.
                Duration esperaPedidoTotal= Duration.between(pedido.tiempoEntraCola, pedido.tiempoEntrega);
                scheduler.setEsperaTotal(scheduler.getEsperaTotal().plus(esperaPedidoTotal));
                long seg = esperaPedidoTotal.toSeconds();
                String listadoPedido = pedido.listadoProductos();
                System.out.println("Pedido de "+ pedido.cliente.getRol()+", Espera en cola miliseg= "+ mili+", Espera total: "+ seg+" segundos "+ listadoPedido);   

                scheduler.llaveArchivo.lock();
                try{
                    FileWriter fw = new FileWriter("src/main/resources/metricaSimRandom.txt", true);
                    fw.write("Pedido de " + pedido.cliente.getNombre().toUpperCase()
                    + " Rol: " + pedido.cliente.getRol().toString().toUpperCase()
                    + " Espera en la cola: " + mili +" miliseg,"
                    + " Espera total:" + seg + "segundos"
                    + listadoPedido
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
