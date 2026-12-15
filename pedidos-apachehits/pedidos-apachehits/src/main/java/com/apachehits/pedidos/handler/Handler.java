package com.apachehits.pedidos.handler;

import com.apachehits.pedidos.model.Pedido;

public abstract class Handler {
    protected Handler proximo;

    public Handler setProximo(Handler proximo) {
        this.proximo = proximo;
        return proximo;
    }

    public boolean handle(Pedido pedido) {
        if (!processar(pedido)) {
            return false;
        }
        if (proximo != null) {
            return proximo.handle(pedido);
        }
        return true;
    }

    protected abstract boolean processar(Pedido pedido);
}
