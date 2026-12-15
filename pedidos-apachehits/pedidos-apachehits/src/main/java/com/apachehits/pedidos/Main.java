package com.apachehits.pedidos;

import com.apachehits.pedidos.model.Item;
import com.apachehits.pedidos.model.Pedido;
import com.apachehits.pedidos.pagamento.PagamentoBoleto;
import com.apachehits.pedidos.pagamento.PagamentoCartao;
import com.apachehits.pedidos.pagamento.PagamentoPix;
import com.apachehits.pedidos.service.PedidoService;

public class Main {
    public static void main(String[] args) {
        PedidoService service = new PedidoService();

        // Cenario 1: Aprovado com desconto de 10% (total 600)
        Pedido pedido1 = new Pedido.Builder()
            .comCliente("Osvaldo")
            .adicionarItem(new Item("Camiseta", 150, 2, 10))
            .adicionarItem(new Item("Bone", 100, 3, 5))
            .comFormaPagamento(new PagamentoPix())
            .build();
        service.processar(pedido1);

        // Cenario 2: Reprovado por cliente invalido
        Pedido pedido2 = new Pedido.Builder()
            .comCliente("")
            .adicionarItem(new Item("Camiseta", 150, 1, 10))
            .comFormaPagamento(new PagamentoCartao())
            .build();
        service.processar(pedido2);

        // Cenario 3: Reprovado por estoque (pede 10, tem 2)
        Pedido pedido3 = new Pedido.Builder()
            .comCliente("Maria")
            .adicionarItem(new Item("Tenis", 300, 10, 2))
            .comFormaPagamento(new PagamentoBoleto())
            .build();
        service.processar(pedido3);

        // Cenario 4: Aprovado sem desconto (total 60)
        Pedido pedido4 = new Pedido.Builder()
            .comCliente("Joao")
            .adicionarItem(new Item("Meia", 30, 2, 20))
            .comFormaPagamento(new PagamentoCartao())
            .build();
        service.processar(pedido4);
    }
}
