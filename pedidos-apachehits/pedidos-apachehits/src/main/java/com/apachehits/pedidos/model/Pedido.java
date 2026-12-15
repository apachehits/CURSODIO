package com.apachehits.pedidos.model;

import com.apachehits.pedidos.pagamento.PagamentoStrategy;
import java.util.ArrayList;
import java.util.List;

public class Pedido {
    private final String cliente;
    private final List<Item> itens;
    private final PagamentoStrategy formaPagamento;
    private final double valorTotal;
    private double desconto;

    private Pedido(Builder builder) {
        this.cliente = builder.cliente;
        this.itens = builder.itens;
        this.formaPagamento = builder.formaPagamento;
        this.valorTotal = calcularTotal();
        this.desconto = 0;
    }

    private double calcularTotal() {
        double total = 0;
        for (Item item : itens) {
            total += item.getPreco() * item.getQuantidade();
        }
        return total;
    }

    public String getCliente() {
        return cliente;
    }

    public List<Item> getItens() {
        return itens;
    }

    public PagamentoStrategy getFormaPagamento() {
        return formaPagamento;
    }

    public double getValorTotal() {
        return valorTotal;
    }

    public double getDesconto() {
        return desconto;
    }

    public double getValorFinal() {
        return valorTotal - desconto;
    }

    public void setDesconto(double desconto) {
        this.desconto = desconto;
    }

    public static class Builder {
        private String cliente;
        private List<Item> itens = new ArrayList<>();
        private PagamentoStrategy formaPagamento;

        public Builder comCliente(String cliente) {
            this.cliente = cliente;
            return this;
        }

        public Builder adicionarItem(Item item) {
            this.itens.add(item);
            return this;
        }

        public Builder comFormaPagamento(PagamentoStrategy formaPagamento) {
            this.formaPagamento = formaPagamento;
            return this;
        }

        public Pedido build() {
            if (formaPagamento == null) {
                throw new IllegalStateException("Forma de pagamento obrigatoria");
            }
            return new Pedido(this);
        }
    }
}
