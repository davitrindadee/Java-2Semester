package br.com.fiap.apostila13.view;

import br.com.fiap.apostila13.dao.ProdutoDao;
import br.com.fiap.apostila13.model.Produto;

import java.sql.SQLException;
import java.util.Scanner;

public class ExemploCadastro {

    static void main(String[] args) throws SQLException, ClassNotFoundException {

        Scanner leitor = new Scanner(System.in);

        System.out.println("Digite o Código!!!");
        int codigo = leitor.nextInt();

        System.out.println("Digite o Nome!!!");
        String nome = leitor.next() + leitor.nextLine();

        System.out.println("Digite a Descrição!!!");
        String descricao = leitor.next() + leitor.nextLine();

        System.out.println("Digite o valor");
        double valor = leitor.nextDouble();

        System.out.println("Digite se tem estoque (true/false)");
        boolean estoque = leitor.nextBoolean();

        Produto produto = new Produto(
                codigo,
                nome,
                descricao,
                valor,
                estoque
        );

        ProdutoDao dao = new ProdutoDao();

        dao.cadastrar(produto);

        System.out.println("Produto cadastrado com sucesso!");

    }//main
}//class