package com.example;
import java.io.FileWriter;
import java.io.IOException;
import java.time.Duration;
import java.time.LocalDateTime;

import com.example.Fuentes.App;
import com.example.Fuentes.Mostrador;
import com.example.Fuentes.Totem;

public class Main {
    public static void main(String[] args) {
        try {
            FileWriter fw = new FileWriter("src/main/resources/metricaSimRandom.txt", false);
            fw.close();
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
        LocalDateTime inicioSimulacion = LocalDateTime.now();
        Scheduler scheduler = Scheduler.getInstancia();
        Thread generado1 = new Thread(new App());
        Thread generado2 = new Thread(new Mostrador());
        Thread generado3 = new Thread(new Totem());
        Thread barista1 = new Thread(new Barista());
        Thread barista2 = new Thread(new Barista());
        Thread barista3 = new Thread(new Barista());
        Thread barista4 = new Thread(new Barista());
        Thread barista5 = new Thread(new Barista());

        generado1.start();
        generado2.start();
        generado3.start();
        barista1.start();
        barista2.start();
        barista3.start();
        barista4.start();
        barista5.start();

        
        try {
            generado1.join();
            generado2.join();
            generado3.join();
            scheduler.marcarGeneradoresTerminados();
            barista1.join();
            barista2.join();
            barista3.join();
            barista4.join();
            barista5.join();
            LocalDateTime finSimulacion = LocalDateTime.now();
            Duration tiempoSim = Duration.between(inicioSimulacion, finSimulacion);
            Long milisegundosSimulacion = tiempoSim.toMillis();
            Long milisegundosCafetera = scheduler.getTiempoCafetera().toMillis();
            double porcentajeCafetera = (double) (milisegundosCafetera*100)/milisegundosSimulacion;
            System.out.println(porcentajeCafetera);
            Duration esperaSalidaCola = scheduler.getEsperaSistema();
            double promedioEsperaSistema = (double) esperaSalidaCola.toMillis()/30;

            double promedioEsperaProfeCola=(double)scheduler.getEsperaProfe().toMillis()/scheduler.getCantidadPedidosProfe();

            Duration esperaSalidaTotal= scheduler.getEsperaTotal();
            double promedioEsperaTotal = (double) esperaSalidaTotal.toSeconds()/30;
        
            FileWriter fw2 = new FileWriter("src/main/resources/metricaSimRandom.txt", true);
            fw2.write("-porcentaje de cafetera usada= "+ porcentajeCafetera + "\n"
                + "-promedio espera en cola total= "+ promedioEsperaSistema +" miliseg \n"
                + "-promedio espera en cola profes="+ promedioEsperaProfeCola+ " miliseg \n"
                + "-promedio espera pedido total= "+ promedioEsperaTotal +" seg\n"
                + "-pedidos que superan el umbral de espera(60s)= " + scheduler.getContadorUmbral()
                + System.lineSeparator());
            fw2.close();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }


    }
}