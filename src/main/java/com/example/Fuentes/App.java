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

public  class App implements IFuentePedido, Runnable {
    private Menu menu;
    private ClientesSimulacion cs;

    //Despues solucionar que sea una instancia de menu para cada uno. Hacer
    //Singleton o estatico
    public App(){
        this.menu = new Menu();
        menu.inicializarMenu();
        this.cs = new ClientesSimulacion();
        cs.inicializarClientes();
    }

    @Override
    public  void generarPedido(Cliente cliente, List<Producto> lista) {
        Pedido pedido = new Pedido(cliente, FuentesEnum.App, lista);
        Scheduler.agregarPedido(pedido);
        
    }

    @Override
    public void run() {
        try{
                int cantidad = 0;
                while (cantidad<10) {
                    Cliente clienteTemp = cs.clienteRandom();
                    ArrayList<Producto> productosTemp = menu.productosRandom();
                    Thread.sleep(5000);
                    this.generarPedido(clienteTemp, productosTemp);
                    System.out.println("App:Generado pedido de: " + clienteTemp.getId()+"cantidad Productos: "+ productosTemp.size());
                    cantidad ++;
                }
                  
            }catch (InterruptedException e) {};
        
    }
}
