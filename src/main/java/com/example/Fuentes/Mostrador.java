package com.example.Fuentes;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import com.example.Cliente;
import com.example.ClientesSimulacion;
import com.example.IFuentePedido;
import com.example.Menu;
import com.example.Pedido;
import com.example.Producto;
import com.example.Scheduler;

public class Mostrador  implements IFuentePedido, Runnable{

    public Mostrador(){
   
    }

    @Override
    public void generarPedido(Cliente cliente, List<Producto> lista) {
        Pedido pedido = new Pedido(cliente, FuentesEnum.Mostrador, lista);
        pedido.tiempoEntraCola = LocalDateTime.now();
        Scheduler.getInstancia().agregarPedido(pedido);
    }

    @Override
    public void run() {
            try{
                ClientesSimulacion cs = ClientesSimulacion.getInstancia();
                Menu menu = Menu.getInstancia();                
                int cantidad = 0;
                while (cantidad<10) {
                    Cliente clienteTemp = cs.clienteRandom();
                    ArrayList<Producto> productosTemp = menu.productosRandom();
                    Thread.sleep(8000);
                    this.generarPedido(clienteTemp, productosTemp);
                    clienteTemp.aumentarFidelidad();                    
                    System.out.println("Mostrador:Generado pedido de: " + clienteTemp.getNombre()+", cantidad Productos: "+ productosTemp.size());                    
                    cantidad++;
                }
                   
            }catch (InterruptedException e) {};        
    }

}
