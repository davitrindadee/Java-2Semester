package br.com.fiap.apostila012.view;

import br.com.fiap.apostila012.model.Produto;

import java.util.Scanner;

public class Exemplo02 {

    static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Instanciando um produto
        Produto produto = new Produto("Churros", 8.00);

        System.out.println("Produto: " + produto.getNome());
        System.out.println("Preço: R$ " + produto.getPreco());

        double desconto;

        // Pergunta o desconto até o usuário digitar um valor válido
        do {
            System.out.print("Digite o valor do desconto: R$ ");
            desconto = scanner.nextDouble();

            if (desconto > produto.getPreco()) {
                System.out.println("Erro! O desconto não pode ser maior que R$ "
                        + produto.getPreco());
            }

            if (desconto < 0) {
                System.out.println("Erro! O desconto não pode ser negativo.");
            }

        } while (desconto > produto.getPreco() || desconto < 0);

        // Calcula o preço final
        double novoPreco = produto.darDesconto(desconto);

        System.out.println("Desconto: R$ " + desconto);
        System.out.println("Preço final: R$ " + novoPreco);

        scanner.close();
    }
}