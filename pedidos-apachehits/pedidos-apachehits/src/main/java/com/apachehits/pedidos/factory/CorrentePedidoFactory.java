package com.apachehits.pedidos.factory;

import com.apachehits.pedidos.handler.AplicarDescontoHandler;
import com.apachehits.pedidos.handler.Handler;
import com.apachehits.pedidos.handler.ProcessarPagamentoHandler;
import com.apachehits.pedidos.handler.ValidarClienteHandler;
import com.apachehits.pedidos.handler.ValidarEstoqueHandler;

public class CorrentePedidoFactory {
    public static Handler criar() {
        Handler validarCliente = new ValidarClienteHandler();
        Handler validarEstoque = new ValidarEstoqueHandler();
        Handler desconto = new AplicarDescontoHandler();
        Handler pagamento = new ProcessarPagamentoHandler();

        validarCliente.setProximo(validarEstoque);
        validarEstoque.setProximo(desconto);
        desconto.setProximo(pagamento);

        return validarCliente;
    }
}
