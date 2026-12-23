/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Adm
 */

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;


public class ProdutosDAO {

    private static final Logger LOGGER = Logger.getLogger(ProdutosDAO.class.getName());

    public boolean cadastrarProduto(ProdutosDTO produto) {
        String sql = "INSERT INTO produtos (nome, valor, status) VALUES (?, ?, ?)";

        try (Connection conn = new conectaDAO().connectDB()) {
            if (conn == null) {
                return false;
            }

            try (PreparedStatement prep = conn.prepareStatement(sql)) {
                prep.setString(1, produto.getNome());
                prep.setInt(2, produto.getValor());
                prep.setString(3, produto.getStatus());

                return prep.executeUpdate() > 0;
            }
        } catch (SQLException erro) {
            LOGGER.log(Level.SEVERE, "Erro ao cadastrar produto", erro);
            return false;
        }
    }

    public ArrayList<ProdutosDTO> listarProdutos() {
        ArrayList<ProdutosDTO> listagem = new ArrayList<>();
        String sql = "SELECT id, nome, valor, status FROM produtos ORDER BY id";

        try (Connection conn = new conectaDAO().connectDB()) {
            if (conn == null) {
                return listagem;
            }

            try (PreparedStatement prep = conn.prepareStatement(sql);
                 ResultSet resultset = prep.executeQuery()) {

                while (resultset.next()) {
                    ProdutosDTO produto = new ProdutosDTO();
                    produto.setId(resultset.getInt("id"));
                    produto.setNome(resultset.getString("nome"));
                    produto.setValor(resultset.getInt("valor"));
                    produto.setStatus(resultset.getString("status"));
                    listagem.add(produto);
                }
            }
        } catch (SQLException erro) {
            LOGGER.log(Level.SEVERE, "Erro ao listar produtos", erro);
        }

        return listagem;
    }

    public boolean venderProduto(int id) {
        String sql = "UPDATE produtos SET status = ? WHERE id = ? AND status <> ?";

        try (Connection conn = new conectaDAO().connectDB()) {
            if (conn == null) {
                return false;
            }

            try (PreparedStatement prep = conn.prepareStatement(sql)) {
                prep.setString(1, "Vendido");
                prep.setInt(2, id);
                prep.setString(3, "Vendido");

                return prep.executeUpdate() > 0;
            }
        } catch (SQLException erro) {
            LOGGER.log(Level.SEVERE, "Erro ao vender produto", erro);
            return false;
        }
    }

}

