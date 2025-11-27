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
import fahen.com.dao.InsumoProdutoDAO;
import fahen.com.model.InsumoProduto;

public class InsumoProdutoDAOImpl implements InsumoProdutoDAO {

    @Override
    public void inserir(InsumoProduto insumoProduto) {
        String sql = "INSERT INTO insumo_produto (produto, insumo, vlr_insumo, total_gasto, custo_total) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = SQLiteConnection.connect();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, insumoProduto.getProdutoId());
            ps.setInt(2, insumoProduto.getInsumoId());
            ps.setDouble(3, insumoProduto.getVlrInsumo());
            ps.setDouble(4, insumoProduto.getTotalGasto());
            ps.setDouble(5, insumoProduto.getCustoTotal());
            ps.executeUpdate();

            ResultSet keys = ps.getGeneratedKeys();
            if (keys.next()) insumoProduto.setIdInsProd(keys.getInt(1));
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao inserir insumo_produto", e);
        }
    }

    @Override
    public void atualizar(InsumoProduto insumoProduto) {
        String sql = "UPDATE insumo_produto SET produto=?, insumo=?, vlr_insumo=?, total_gasto=?, custo_total=? WHERE id_ins_prod=?";
        try (Connection conn = SQLiteConnection.connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, insumoProduto.getProdutoId());
            ps.setInt(2, insumoProduto.getInsumoId());
            ps.setDouble(3, insumoProduto.getVlrInsumo());
            ps.setDouble(4, insumoProduto.getTotalGasto());
            ps.setDouble(5, insumoProduto.getCustoTotal());
            ps.setInt(6, insumoProduto.getIdInsProd());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao atualizar insumo_produto", e);
        }
    }

    @Override
    public void deletar(int idInsProd) {
        String sql = "DELETE FROM insumo_produto WHERE id_ins_prod=?";
        try (Connection conn = SQLiteConnection.connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idInsProd);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao deletar insumo_produto", e);
        }
    }

    @Override
    public Optional<InsumoProduto> buscarPorId(int idInsProd) {
        String sql = "SELECT * FROM insumo_produto WHERE id_ins_prod=?";
        try (Connection conn = SQLiteConnection.connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idInsProd);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return Optional.of(map(rs));
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar insumo_produto por ID", e);
        }
        return Optional.empty();
    }

    @Override
    public List<InsumoProduto> listarTodos() {
        String sql = "SELECT * FROM insumo_produto ORDER BY id_ins_prod DESC";
        List<InsumoProduto> lista = new ArrayList<>();
        try (Connection conn = SQLiteConnection.connect();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) lista.add(map(rs));
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar insumo_produto", e);
        }
        return lista;
    }

    @Override
    public List<InsumoProduto> listarPorProduto(int produtoId) {
        String sql = "SELECT * FROM insumo_produto WHERE produto=?";
        List<InsumoProduto> lista = new ArrayList<>();
        try (Connection conn = SQLiteConnection.connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, produtoId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) lista.add(map(rs));
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar insumo_produto por produto", e);
        }
        return lista;
    }

    @Override
    public List<InsumoProduto> listarPorInsumo(int insumoId) {
        String sql = "SELECT * FROM insumo_produto WHERE insumo=?";
        List<InsumoProduto> lista = new ArrayList<>();
        try (Connection conn = SQLiteConnection.connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, insumoId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) lista.add(map(rs));
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar insumo_produto por insumo", e);
        }
        return lista;
    }

    private InsumoProduto map(ResultSet rs) throws SQLException {
        InsumoProduto ip = new InsumoProduto();
        ip.setIdInsProd(rs.getInt("id_ins_prod"));
        ip.setProdutoId(rs.getInt("produto"));
        ip.setInsumoId(rs.getInt("insumo"));
        ip.setVlrInsumo(rs.getDouble("vlr_insumo"));
        ip.setTotalGasto(rs.getDouble("total_gasto"));
        ip.setCustoTotal(rs.getDouble("custo_total"));
        return ip;
    }
}