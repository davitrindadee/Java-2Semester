package br.com.fiap.apostila012.model;

public class Produto {

    private String nome;
    private double preco;

    public double darDesconto(double desconto) {

        // Validar se o desconto é maior que o preço
        if (desconto > preco) {
            throw new RuntimeException("Erro: o desconto não pode ser maior que o preço!!!");
        }

        // Validar se o desconto é positivo
        else if (desconto < 0) {
            throw new RuntimeException("Erro: o desconto não pode ser negativo!!!");
        }

        return preco - desconto;
    }

    public Produto(String nome, double preco) {
        this.nome = nome;
        this.preco = preco;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome, double preco) {
        this.nome = nome;
        this.preco = preco;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }
}