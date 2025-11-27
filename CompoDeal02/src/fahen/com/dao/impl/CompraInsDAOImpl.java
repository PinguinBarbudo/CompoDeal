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
import fahen.com.dao.CompraInsDAO;
import fahen.com.model.CompraIns;

public class CompraInsDAOImpl implements CompraInsDAO {

    @Override
    public void inserir(CompraIns compra) {
        String sql = "INSERT INTO compra_ins (data_compra, fornecedor, total, forma_pagamento, parcelas, valor_parcela, status, observacao) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = SQLiteConnection.connect();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, compra.getDataCompra());
            ps.setInt(2, compra.getFornecedorId());
            ps.setDouble(3, compra.getTotal());
            ps.setInt(4, compra.getFormaPagamentoId());
            ps.setInt(5, compra.getParcelas());
            ps.setDouble(6, compra.getValorParcela());
            ps.setString(7, compra.getStatus());
            ps.setBytes(8, compra.getObservacao());
            ps.executeUpdate();

            ResultSet keys = ps.getGeneratedKeys();
            if (keys.next()) compra.setIdCompra(keys.getInt(1));
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao inserir compra_ins", e);
        }
    }

    @Override
    public void atualizar(CompraIns compra) {
        String sql = "UPDATE compra_ins SET data_compra=?, fornecedor=?, total=?, forma_pagamento=?, parcelas=?, valor_parcela=?, status=?, observacao=? WHERE id_compra=?";
        try (Connection conn = SQLiteConnection.connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, compra.getDataCompra());
            ps.setInt(2, compra.getFornecedorId());
            ps.setDouble(3, compra.getTotal());
            ps.setInt(4, compra.getFormaPagamentoId());
            ps.setInt(5, compra.getParcelas());
            ps.setDouble(6, compra.getValorParcela());
            ps.setString(7, compra.getStatus());
            ps.setBytes(8, compra.getObservacao());
            ps.setInt(9, compra.getIdCompra());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao atualizar compra_ins", e);
        }
    }

    @Override
    public void deletar(int idCompra) {
        String sql = "DELETE FROM compra_ins WHERE id_compra=?";
        try (Connection conn = SQLiteConnection.connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idCompra);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao deletar compra_ins", e);
        }
    }

    @Override
    public Optional<CompraIns> buscarPorId(int idCompra) {
        String sql = "SELECT * FROM compra_ins WHERE id_compra=?";
        try (Connection conn = SQLiteConnection.connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idCompra);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return Optional.of(map(rs));
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar compra_ins por ID", e);
        }
        return Optional.empty();
    }

    @Override
    public List<CompraIns> listarTodos() {
        String sql = "SELECT * FROM compra_ins ORDER BY id_compra DESC";
        List<CompraIns> lista = new ArrayList<>();
        try (Connection conn = SQLiteConnection.connect();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) lista.add(map(rs));
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar compra_ins", e);
        }
        return lista;
    }

    @Override
    public List<CompraIns> listarPorFornecedor(int fornecedorId) {
        String sql = "SELECT * FROM compra_ins WHERE fornecedor=?";
        List<CompraIns> lista = new ArrayList<>();
        try (Connection conn = SQLiteConnection.connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, fornecedorId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) lista.add(map(rs));
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar compra_ins por fornecedor", e);
        }
        return lista;
    }

    private CompraIns map(ResultSet rs) throws SQLException {
        CompraIns c = new CompraIns();
        c.setIdCompra(rs.getInt("id_compra"));
        c.setDataCompra(rs.getString("data_compra"));
        c.setFornecedorId(rs.getInt("fornecedor"));
        c.setTotal(rs.getDouble("total"));
        c.setFormaPagamentoId(rs.getInt("forma_pagamento"));
        c.setParcelas(rs.getInt("parcelas"));
        c.setValorParcela(rs.getDouble("valor_parcela"));
        c.setStatus(rs.getString("status"));
        c.setObservacao(rs.getBytes("observacao"));
        return c;
    }
}