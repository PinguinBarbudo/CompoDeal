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
import fahen.com.dao.ImagemInsumoDAO;
import fahen.com.model.ImagemInsumo;

public class ImagemInsumoDAOImpl implements ImagemInsumoDAO {

    @Override
    public void inserir(ImagemInsumo imagem) {
        String sql = "INSERT INTO imagem_insumo (descricao, caminho_imagem) VALUES (?, ?)";
        try (Connection conn = SQLiteConnection.connect();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, imagem.getDescricao());
            ps.setBytes(2, imagem.getCaminhoImagem());
            ps.executeUpdate();

            ResultSet keys = ps.getGeneratedKeys();
            if (keys.next()) imagem.setIdImagem(keys.getInt(1));
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao inserir imagem de insumo", e);
        }
    }

    @Override
    public void atualizar(ImagemInsumo imagem) {
        String sql = "UPDATE imagem_insumo SET descricao=?, caminho_imagem=? WHERE id_imagem=?";
        try (Connection conn = SQLiteConnection.connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, imagem.getDescricao());
            ps.setBytes(2, imagem.getCaminhoImagem());
            ps.setInt(3, imagem.getIdImagem());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao atualizar imagem de insumo", e);
        }
    }

    @Override
    public void deletar(int idImagem) {
        String sql = "DELETE FROM imagem_insumo WHERE id_imagem=?";
        try (Connection conn = SQLiteConnection.connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idImagem);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao deletar imagem de insumo", e);
        }
    }

    @Override
    public Optional<ImagemInsumo> buscarPorId(int idImagem) {
        String sql = "SELECT * FROM imagem_insumo WHERE id_imagem=?";
        try (Connection conn = SQLiteConnection.connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idImagem);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return Optional.of(map(rs));
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar imagem de insumo por ID", e);
        }
        return Optional.empty();
    }

    @Override
    public List<ImagemInsumo> listarTodos() {
        String sql = "SELECT * FROM imagem_insumo ORDER BY id_imagem DESC";
        List<ImagemInsumo> lista = new ArrayList<>();
        try (Connection conn = SQLiteConnection.connect();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) lista.add(map(rs));
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar imagens de insumo", e);
        }
        return lista;
    }

    private ImagemInsumo map(ResultSet rs) throws SQLException {
        ImagemInsumo img = new ImagemInsumo();
        img.setIdImagem(rs.getInt("id_imagem"));
        img.setDescricao(rs.getString("descricao"));
        img.setCaminhoImagem(rs.getBytes("caminho_imagem"));
        return img;
    }
}