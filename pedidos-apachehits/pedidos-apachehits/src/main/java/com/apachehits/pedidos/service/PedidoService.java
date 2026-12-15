package com.apachehits.pedidos.service;

import com.apachehits.pedidos.factory.CorrentePedidoFactory;
import com.apachehits.pedidos.handler.Handler;
import com.apachehits.pedidos.model.Pedido;

public class PedidoService {
    private final Handler corrente;

    public PedidoService() {
        this.corrente = CorrentePedidoFactory.criar();
    }

    public boolean processar(Pedido pedido) {
        System.out.println("\n--- Processando pedido de: " + pedido.getCliente() + " ---");
        boolean aprovado = corrente.handle(pedido);
        if (aprovado) {
            System.out.println("Resultado: Pedido APROVADO. Valor final: R$ " + pedido.getValorFinal());
        } else {
            System.out.println("Resultado: Pedido REPROVADO.");
        }
        return aprovado;
    }
}
