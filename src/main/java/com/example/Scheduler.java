package com.example;
import java.util.concurrent.locks.ReentrantLock;
import java.util.*;
public class Scheduler {

    public static ReentrantLock cafetera =new ReentrantLock();
    public static ReentrantLock cajaRegistradora = new ReentrantLock();
    public Queue<Producto> prioridadCola= new PriorityQueue<>();
    
}
