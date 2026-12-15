package com.apachehits.pedidos.handler;

import com.apachehits.pedidos.model.Pedido;

public class AplicarDescontoHandler extends Handler {
    @Override
    protected boolean processar(Pedido pedido) {
        double total = pedido.getValorTotal();
        double desconto = 0;

        if (total >= 500) {
            desconto = total * 0.10;
        } else if (total >= 200) {
            desconto = total * 0.05;
        }

        pedido.setDesconto(desconto);
        System.out.println("[OK] Desconto aplicado: R$ " + desconto + " | Total: R$ " + total + " | Final: R$ " + pedido.getValorFinal());
        return true;
    }
}
