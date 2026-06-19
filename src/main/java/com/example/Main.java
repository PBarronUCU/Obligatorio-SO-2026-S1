package com.example;
import com.example.Fuentes.App;
import com.example.Fuentes.Mostrador;
import com.example.Fuentes.Totem;

public class Main {
    public static void main(String[] args) {
        Scheduler scheduler = Scheduler.getInstancia();
        Thread generado1 = new Thread(new App());
        Thread generado2 = new Thread(new Mostrador());
        Thread generado3 = new Thread(new Totem());
        generado1.start();
        generado2.start();
        generado3.start();

        try {
            generado1.join();
            generado2.join();
            generado3.join();
            scheduler.printearCola();
        } catch (Exception e) {
            // TODO: handle exception
        }
    }
}