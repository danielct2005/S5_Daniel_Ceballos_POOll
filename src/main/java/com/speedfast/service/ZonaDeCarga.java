package com.speedfast.service;

import com.speedfast.model.Pedido; // Importante para que reconozca la clase
import java.util.LinkedList;
import java.util.Queue;

public class ZonaDeCarga {
    private final Queue<Pedido> pedidos = new LinkedList<>();

    public synchronized void agregarPedido(Pedido p) {
        pedidos.add(p);
        System.out.println(p.toString() + " agregado a zona de carga.");
    }

    public synchronized Pedido retirarPedido() {
        return pedidos.poll();
    }
}