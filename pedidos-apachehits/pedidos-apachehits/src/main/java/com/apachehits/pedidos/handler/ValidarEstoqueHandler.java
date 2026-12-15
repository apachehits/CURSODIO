package com.apachehits.pedidos.handler;

import com.apachehits.pedidos.model.Item;
import com.apachehits.pedidos.model.Pedido;

public class ValidarEstoqueHandler extends Handler {
    @Override
    protected boolean processar(Pedido pedido) {
        for (Item item : pedido.getItens()) {
            if (item.getQuantidade() <= 0) {
                System.out.println("[REPROVADO] Quantidade invalida para: " + item.getNome());
                return false;
            }
            if (item.getQuantidade() > item.getEstoqueDisponivel()) {
                System.out.println("[REPROVADO] Sem estoque para: " + item.getNome()
                    + " | Pedido: " + item.getQuantidade()
                    + " | Disponivel: " + item.getEstoqueDisponivel());
                return false;
            }
        }
        System.out.println("[OK] Estoque validado.");
        return true;
    }
}
