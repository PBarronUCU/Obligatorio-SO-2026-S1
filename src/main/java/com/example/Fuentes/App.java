package com.example.Fuentes;

import java.util.List;

import com.example.Cliente;
import com.example.IFuentePedido;
import com.example.Pedido;
import com.example.Producto;
import com.example.Scheduler;

public class App implements IFuentePedido {

    @Override
    public void generarPedido(Cliente cliente, List<Producto> lista) {
        Pedido pedido = new Pedido(cliente, this, lista);
        Scheduler.agregarPedido(pedido);
        
    }

}
