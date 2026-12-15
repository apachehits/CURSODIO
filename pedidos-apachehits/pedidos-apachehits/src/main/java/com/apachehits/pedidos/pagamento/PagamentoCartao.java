package com.apachehits.pedidos.pagamento;

public class PagamentoCartao implements PagamentoStrategy {
    @Override
    public void pagar(double valor) {
        System.out.println("Pagando R$ " + valor + " via Cartao de Credito.");
    }

    @Override
    public String nome() {
        return "Cartao de Credito";
    }
}
