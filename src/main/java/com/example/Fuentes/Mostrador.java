package com.example.Fuentes;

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
    private Menu menu;
    private ClientesSimulacion cs;

    public Mostrador(){
        this.menu = new Menu();
        menu.inicializarMenu();
        this.cs = new ClientesSimulacion();
        cs.inicializarClientes();        
    }

    @Override
    public void generarPedido(Cliente cliente, List<Producto> lista) {
        Pedido pedido = new Pedido(cliente, FuentesEnum.Mostrador, lista);
        Scheduler.agregarPedido(pedido);
    }

    @Override
    public void run() {
            try{
                int cantidad = 0;
                while (cantidad<10) {
                    Cliente clienteTemp = cs.clienteRandom();
                    ArrayList<Producto> productosTemp = menu.productosRandom();
                    Thread.sleep(8000);
                    this.generarPedido(clienteTemp, productosTemp);
                    System.out.println("Mostrador:Generado pedido de: " + clienteTemp.getId()+"cantidad Productos: "+ productosTemp.size());                    
                    cantidad++;
                }
                   
            }catch (InterruptedException e) {};        
    }

}
