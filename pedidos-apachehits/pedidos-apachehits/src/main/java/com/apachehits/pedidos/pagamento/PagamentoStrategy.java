package com.apachehits.pedidos.pagamento;

public interface PagamentoStrategy {
    void pagar(double valor);
    String nome();
}
