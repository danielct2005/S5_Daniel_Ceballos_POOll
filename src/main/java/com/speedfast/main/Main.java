package com.speedfast.main;

import com.speedfast.model.Pedido;
import com.speedfast.service.ZonaDeCarga;
import com.speedfast.service.Repartidor;

public class Main {
    public static void main(String[] args) {
        System.out.println("[Zona de carga inicializada]\n");

        ZonaDeCarga zona = new ZonaDeCarga();

        // Paso 5: Agregar al menos 5 pedidos
        zona.agregarPedido(new Pedido(1, "Santiago Centro"));
        zona.agregarPedido(new Pedido(2, "Providencia"));
        zona.agregarPedido(new Pedido(3, "Ñuñoa"));
        zona.agregarPedido(new Pedido(4, "Recoleta"));
        zona.agregarPedido(new Pedido(5, "Las Condes"));

        System.out.println("\n--- Iniciando Reparto ---\n");

        // Crear 3 hilos de repartidores
        Thread t1 = new Thread(new Repartidor("Juan", zona));
        Thread t2 = new Thread(new Repartidor("Camila", zona));
        Thread t3 = new Thread(new Repartidor("Pedro", zona));

        t1.start();
        t2.start();
        t3.start();

        try {
            t1.join();
            t2.join();
            t3.join();
        } catch (InterruptedException e) {
            System.out.println("Error esperando hilos.");
        }

        System.out.println("\n[Zona de carga vacía]");
        System.out.println("Todos los pedidos han sido entregados correctamente.");
    }
}