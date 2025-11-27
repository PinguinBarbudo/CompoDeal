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
import fahen.com.dao.InsumoDAO;
import fahen.com.model.Insumo;

public class InsumoDAOImpl implements InsumoDAO {

    @Override
    public void inserir(Insumo insumo) {
        String sql = "INSERT INTO insumo (nome, descricao, volume, unidade_medida, quantidade_disponivel, valor_unitario) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = SQLiteConnection.connect();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, insumo.getNome());
            ps.setString(2, insumo.getDescricao());
            ps.setInt(3, insumo.getVolume());
            ps.setString(4, insumo.getUnidadeMedida());
            ps.setInt(5, insumo.getQuantidadeDisponivel());
            ps.setDouble(6, insumo.getValorUnitario());
            ps.executeUpdate();

            ResultSet keys = ps.getGeneratedKeys();
            if (keys.next()) insumo.setIdInsumo(keys.getInt(1));
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao inserir insumo", e);
        }
    }

    @Override
    public void atualizar(Insumo insumo) {
        String sql = "UPDATE insumo SET nome=?, descricao=?, volume=?, unidade_medida=?, quantidade_disponivel=?, valor_unitario=? WHERE id_insumo=?";
        try (Connection conn = SQLiteConnection.connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, insumo.getNome());
            ps.setString(2, insumo.getDescricao());
            ps.setInt(3, insumo.getVolume());
            ps.setString(4, insumo.getUnidadeMedida());
            ps.setInt(5, insumo.getQuantidadeDisponivel());
            ps.setDouble(6, insumo.getValorUnitario());
            ps.setInt(7, insumo.getIdInsumo());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao atualizar insumo", e);
        }
    }

    @Override
    public void deletar(int idInsumo) {
        String sql = "DELETE FROM insumo WHERE id_insumo=?";
        try (Connection conn = SQLiteConnection.connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idInsumo);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao deletar insumo", e);
        }
    }

    @Override
    public Optional<Insumo> buscarPorId(int idInsumo) {
        String sql = "SELECT * FROM insumo WHERE id_insumo=?";
        try (Connection conn = SQLiteConnection.connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idInsumo);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return Optional.of(map(rs));
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar insumo por ID", e);
        }
        return Optional.empty();
    }

    @Override
    public List<Insumo> listarTodos() {
        String sql = "SELECT * FROM insumo ORDER BY id_insumo DESC";
        List<Insumo> lista = new ArrayList<>();
        try (Connection conn = SQLiteConnection.connect();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) lista.add(map(rs));
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar insumos", e);
        }
        return lista;
    }

    private Insumo map(ResultSet rs) throws SQLException {
        Insumo i = new Insumo();
        i.setIdInsumo(rs.getInt("id_insumo"));
        i.setNome(rs.getString("nome"));
        i.setDescricao(rs.getString("descricao"));
        i.setVolume(rs.getInt("volume"));
        i.setUnidadeMedida(rs.getString("unidade_medida"));
        i.setQuantidadeDisponivel(rs.getInt("quantidade_disponivel"));
        i.setValorUnitario(rs.getDouble("valor_unitario"));
        return i;
    }
}