package com.apachehits.pedidos.handler;

import com.apachehits.pedidos.model.Pedido;

public class ProcessarPagamentoHandler extends Handler {
    @Override
    protected boolean processar(Pedido pedido) {
        if (pedido.getFormaPagamento() == null) {
            System.out.println("[REPROVADO] Forma de pagamento nao informada.");
            return false;
        }
        pedido.getFormaPagamento().pagar(pedido.getValorFinal());
        System.out.println("[OK] Pagamento processado via " + pedido.getFormaPagamento().nome());
        return true;
    }
}
