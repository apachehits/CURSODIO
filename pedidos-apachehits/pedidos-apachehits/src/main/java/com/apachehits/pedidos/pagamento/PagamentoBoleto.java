package com.apachehits.pedidos.pagamento;

public class PagamentoBoleto implements PagamentoStrategy {
    @Override
    public void pagar(double valor) {
        System.out.println("Gerando boleto de R$ " + valor + ".");
    }

    @Override
    public String nome() {
        return "Boleto";
    }
}
