package com.apachehits.pedidos.model;

public class Item {
    private final String nome;
    private final double preco;
    private final int quantidade;
    private final int estoqueDisponivel;

    public Item(String nome, double preco, int quantidade, int estoqueDisponivel) {
        this.nome = nome;
        this.preco = preco;
        this.quantidade = quantidade;
        this.estoqueDisponivel = estoqueDisponivel;
    }

    public String getNome() {
        return nome;
    }

    public double getPreco() {
        return preco;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public int getEstoqueDisponivel() {
        return estoqueDisponivel;
    }
}
