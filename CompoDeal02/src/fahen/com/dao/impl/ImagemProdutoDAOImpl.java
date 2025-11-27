package fahen.com.dao.impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import fahen.com.connection.SQLiteConnection;
import fahen.com.dao.ImagemProdutoDAO;
import fahen.com.model.ImagemProduto;

public class ImagemProdutoDAOImpl implements ImagemProdutoDAO {

    @Override
    public void inserir(ImagemProduto imagem) {
        String sql = "INSERT INTO imagem_produto (descricao, caminho_imagem) VALUES (?, ?)";
        try (Connection conn = SQLiteConnection.connect();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, imagem.getDescricao());
            ps.setBytes(2, imagem.getCaminhoImagem());
            ps.executeUpdate();

            ResultSet keys = ps.getGeneratedKeys();
            if (keys.next()) imagem.setIdImagem(keys.getInt(1));
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao inserir imagem de produto", e);
        }
    }

    @Override
    public void atualizar(ImagemProduto imagem) {
        String sql = "UPDATE imagem_produto SET descricao=?, caminho_imagem=? WHERE id_imagem=?";
        try (Connection conn = SQLiteConnection.connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, imagem.getDescricao());
            ps.setBytes(2, imagem.getCaminhoImagem());
            ps.setInt(3, imagem.getIdImagem());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao atualizar imagem de produto", e);
        }
    }

    @Override
    public void deletar(int idImagem) {
        String sql = "DELETE FROM imagem_produto WHERE id_imagem=?";
        try (Connection conn = SQLiteConnection.connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idImagem);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao deletar imagem de produto", e);
        }
    }

    @Override
    public Optional<ImagemProduto> buscarPorId(int idImagem) {
        String sql = "SELECT * FROM imagem_produto WHERE id_imagem=?";
        try (Connection conn = SQLiteConnection.connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idImagem);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return Optional.of(map(rs));
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar imagem de produto por ID", e);
        }
        return Optional.empty();
    }

    @Override
    public List<ImagemProduto> listarTodos() {
        String sql = "SELECT * FROM imagem_produto ORDER BY id_imagem DESC";
        List<ImagemProduto> lista = new ArrayList<>();
        try (Connection conn = SQLiteConnection.connect();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) lista.add(map(rs));
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar imagens de produto", e);
        }
        return lista;
    }

    private ImagemProduto map(ResultSet rs) throws SQLException {
        ImagemProduto img = new ImagemProduto();
        img.setIdImagem(rs.getInt("id_imagem"));
        img.setDescricao(rs.getString("descricao"));
        img.setCaminhoImagem(rs.getBytes("caminho_imagem"));
        return img;
    }
}