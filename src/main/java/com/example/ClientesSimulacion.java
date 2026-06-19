package com.example;

//Lista de clientes disponibles, es auxiliar para realizar la simulacion.

import java.util.ArrayList;
import java.util.Random;

public  class ClientesSimulacion {
    private static ClientesSimulacion instancia;
    public ArrayList<Cliente> clientes;

    private ClientesSimulacion(){
        this.clientes = new ArrayList<>();
        inicializarClientes();
    }

    public static ClientesSimulacion getInstancia(){
        if(instancia == null){
            instancia = new ClientesSimulacion();
        }
        return instancia;        
    }

    public void inicializarClientes(){
        clientes.add(new Cliente(0, RolCliente.Profesor));
        clientes.add(new Cliente(1, RolCliente.Alumno));
        clientes.add(new Cliente(2, RolCliente.Alumno));

    }

    public Cliente clienteRandom(){
        Random random = new Random();
        int indice = random.nextInt(0,clientes.size());
        return clientes.get(indice);
    }
    
}


