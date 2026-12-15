package com.apachehits.pedidos.handler;

import com.apachehits.pedidos.model.Pedido;

public class ValidarClienteHandler extends Handler {
    @Override
    protected boolean processar(Pedido pedido) {
        if (pedido.getCliente() == null || pedido.getCliente().isBlank()) {
            System.out.println("[REPROVADO] Cliente invalido.");
            return false;
        }
        System.out.println("[OK] Cliente validado: " + pedido.getCliente());
        return true;
    }
}
