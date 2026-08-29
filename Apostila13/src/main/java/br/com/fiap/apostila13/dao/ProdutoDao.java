package br.com.fiap.apostila13.dao;

import br.com.fiap.apostila13.factory.ConnectionFactory;
import br.com.fiap.apostila13.model.Produto;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ProdutoDao {

    private Connection conexao;

    public ProdutoDao() throws SQLException, ClassNotFoundException {
        conexao = ConnectionFactory.getConnection();
    }

    // CREATE - Cadastrar
    public void cadastrar(Produto produto) throws SQLException {

        PreparedStatement stmt = conexao.prepareStatement(
                "insert into t_jdbc_produto " +
                        "(cd_produto, nm_produto, ds_produto, vl_produto, st_estoque) " +
                        "values (?, ?, ?, ?, ?)"
        );

        stmt.setInt(1, produto.getCodigo());
        stmt.setString(2, produto.getNome());
        stmt.setString(3, produto.getDescricao());
        stmt.setDouble(4, produto.getValor());
        stmt.setBoolean(5, produto.isTemEstoque());

        stmt.executeUpdate();
    }

    // READ - Buscar um produto
    public Produto buscar(int codigo) throws SQLException {

        PreparedStatement stmt = conexao.prepareStatement(
                "select * from t_jdbc_produto where cd_produto = ?"
        );

        stmt.setInt(1, codigo);

        ResultSet resultado = stmt.executeQuery();

        if (resultado.next()) {

            Produto produto = new Produto();

            produto.setCodigo(resultado.getInt("cd_produto"));
            produto.setNome(resultado.getString("nm_produto"));
            produto.setDescricao(resultado.getString("ds_produto"));
            produto.setValor(resultado.getDouble("vl_produto"));
            produto.setTemEstoque(resultado.getBoolean("st_estoque"));

            return produto;
        }

        return null;
    }

    // READ - Listar todos os produtos
    public List<Produto> listar() throws SQLException {

        List<Produto> produtos = new ArrayList<>();

        PreparedStatement stmt = conexao.prepareStatement(
                "select * from t_jdbc_produto"
        );

        ResultSet resultado = stmt.executeQuery();

        while (resultado.next()) {

            Produto produto = new Produto();

            produto.setCodigo(resultado.getInt("cd_produto"));
            produto.setNome(resultado.getString("nm_produto"));
            produto.setDescricao(resultado.getString("ds_produto"));
            produto.setValor(resultado.getDouble("vl_produto"));
            produto.setTemEstoque(resultado.getBoolean("st_estoque"));

            produtos.add(produto);
        }

        return produtos;
    }

    // UPDATE - Atualizar produto
    public void atualizar(Produto produto) throws SQLException {

        PreparedStatement stmt = conexao.prepareStatement(
                "update t_jdbc_produto set " +
                        "nm_produto = ?, " +
                        "ds_produto = ?, " +
                        "vl_produto = ?, " +
                        "st_estoque = ? " +
                        "where cd_produto = ?"
        );

        stmt.setString(1, produto.getNome());
        stmt.setString(2, produto.getDescricao());
        stmt.setDouble(3, produto.getValor());
        stmt.setBoolean(4, produto.isTemEstoque());
        stmt.setInt(5, produto.getCodigo());

        stmt.executeUpdate();
    }

    // DELETE - Apagar produto
    public void apagar(int codigo) throws SQLException {

        PreparedStatement stmt = conexao.prepareStatement(
                "delete from t_jdbc_produto where cd_produto = ?"
        );

        stmt.setInt(1, codigo);

        stmt.executeUpdate();
    }
}