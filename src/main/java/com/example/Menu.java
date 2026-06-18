package com.example;
//Lista de productos disponibles, es auxiliar para realizar la simulacion.
import java.util.ArrayList;
import java.util.Random;
import com.example.Producto;

public class Menu {
    public ArrayList<Producto> menu;

    public Menu(){
        this.menu = new ArrayList<Producto>();
    };


    public  ArrayList<Producto> productosRandom(){
        Random random1 = new Random();
        Random random2 = new Random();
        ArrayList<Producto> resultado = new ArrayList<Producto>();
        int cantidad = random1.nextInt(1, menu.size()); //es no inclusive al final, por lo que no puede agarrar todo
        for(int i=0;i<cantidad;i++){
            int indice = random2.nextInt(0, menu.size());
            resultado.add(menu.get(indice));
        }
        return resultado;
    }

    public void inicializarMenu(){
        menu.add(new Producto("Cafe", 2));
        menu.add(new Producto("Sandwich", 5));
        menu.add(new Producto("Agua",1));
        menu.add(new Producto("Mani Japones",3));
        
        
    }

}
