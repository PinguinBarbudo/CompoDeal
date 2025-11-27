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
import fahen.com.dao.CompraInsumoDAO;
import fahen.com.model.CompraInsumo;

public class CompraInsumoDAOImpl implements CompraInsumoDAO {

    @Override
    public void inserir(CompraInsumo item) {
        String sql = "INSERT INTO compra_insumo (compra, insumo, estoque_anterior, quantidade, total, valor_unitario) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = SQLiteConnection.connect();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, item.getCompraId());
            ps.setInt(2, item.getInsumoId());
            ps.setInt(3, item.getEstoqueAnterior());
            ps.setInt(4, item.getQuantidade());
            ps.setDouble(5, item.getTotal());
            ps.setDouble(6, item.getValorUnitario());
            ps.executeUpdate();

            ResultSet keys = ps.getGeneratedKeys();
            if (keys.next()) item.setIdCompraInsumo(keys.getInt(1));
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao inserir compra_insumo", e);
        }
    }

    @Override
    public void atualizar(CompraInsumo item) {
        String sql = "UPDATE compra_insumo SET compra=?, insumo=?, estoque_anterior=?, quantidade=?, total=?, valor_unitario=? WHERE id_compra_ins=?";
        try (Connection conn = SQLiteConnection.connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, item.getCompraId());
            ps.setInt(2, item.getInsumoId());
            ps.setInt(3, item.getEstoqueAnterior());
            ps.setInt(4, item.getQuantidade());
            ps.setDouble(5, item.getTotal());
            ps.setDouble(6, item.getValorUnitario());
            ps.setInt(7, item.getIdCompraInsumo());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao atualizar compra_insumo", e);
        }
    }

    @Override
    public void deletar(int idCompraInsumo) {
        String sql = "DELETE FROM compra_insumo WHERE id_compra_ins=?";
        try (Connection conn = SQLiteConnection.connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idCompraInsumo);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao deletar compra_insumo", e);
        }
    }

    @Override
    public Optional<CompraInsumo> buscarPorId(int idCompraInsumo) {
        String sql = "SELECT * FROM compra_insumo WHERE id_compra_ins=?";
        try (Connection conn = SQLiteConnection.connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idCompraInsumo);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return Optional.of(map(rs));
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar compra_insumo por ID", e);
        }
        return Optional.empty();
    }

    @Override
    public List<CompraInsumo> listarTodos() {
        String sql = "SELECT * FROM compra_insumo ORDER BY id_compra_ins DESC";
        List<CompraInsumo> lista = new ArrayList<>();
        try (Connection conn = SQLiteConnection.connect();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) lista.add(map(rs));
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar compra_insumo", e);
        }
        return lista;
    }

    @Override
    public List<CompraInsumo> listarPorCompra(int compraId) {
        String sql = "SELECT * FROM compra_insumo WHERE compra=?";
        List<CompraInsumo> lista = new ArrayList<>();
        try (Connection conn = SQLiteConnection.connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, compraId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) lista.add(map(rs));
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar compra_insumo por compra", e);
        }
        return lista;
    }

    @Override
    public List<CompraInsumo> listarPorInsumo(int insumoId) {
        String sql = "SELECT * FROM compra_insumo WHERE insumo=?";
        List<CompraInsumo> lista = new ArrayList<>();
        try (Connection conn = SQLiteConnection.connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, insumoId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) lista.add(map(rs));
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar compra_insumo por insumo", e);
        }
        return lista;
    }

    private CompraInsumo map(ResultSet rs) throws SQLException {
        CompraInsumo item = new CompraInsumo();
        item.setIdCompraInsumo(rs.getInt("id_compra_ins"));
        item.setCompraId(rs.getInt("compra"));
        item.setInsumoId(rs.getInt("insumo"));
        item.setEstoqueAnterior(rs.getInt("estoque_anterior"));
        item.setQuantidade(rs.getInt("quantidade"));
        item.setTotal(rs.getDouble("total"));
        item.setValorUnitario(rs.getDouble("valor_unitario"));
        return item;
    }
}