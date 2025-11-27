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
import fahen.com.dao.CompraProdDAO;
import fahen.com.model.CompraProd;

public class CompraProdDAOImpl implements CompraProdDAO {

    @Override
    public void inserir(CompraProd compra) {
        String sql = "INSERT INTO compra_prod (data_compra, fornecedor, total, forma_pagamento, parcelas, valor_parcelas, status, observacao) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = SQLiteConnection.connect();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, compra.getDataCompra());
            ps.setInt(2, compra.getFornecedorId());
            ps.setDouble(3, compra.getTotal());
            ps.setString(4, compra.getFormaPagamento());
            ps.setInt(5, compra.getParcelas());
            ps.setDouble(6, compra.getValorParcelas());
            ps.setString(7, compra.getStatus());
            ps.setBytes(8, compra.getObservacao());
            ps.executeUpdate();

            ResultSet keys = ps.getGeneratedKeys();
            if (keys.next()) compra.setIdCompraProd(keys.getInt(1));
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao inserir compra_prod", e);
        }
    }

    @Override
    public void atualizar(CompraProd compra) {
        String sql = "UPDATE compra_prod SET data_compra=?, fornecedor=?, total=?, forma_pagamento=?, parcelas=?, valor_parcelas=?, status=?, observacao=? WHERE id_compra_prod=?";
        try (Connection conn = SQLiteConnection.connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, compra.getDataCompra());
            ps.setInt(2, compra.getFornecedorId());
            ps.setDouble(3, compra.getTotal());
            ps.setString(4, compra.getFormaPagamento());
            ps.setInt(5, compra.getParcelas());
            ps.setDouble(6, compra.getValorParcelas());
            ps.setString(7, compra.getStatus());
            ps.setBytes(8, compra.getObservacao());
            ps.setInt(9, compra.getIdCompraProd());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao atualizar compra_prod", e);
        }
    }

    @Override
    public void deletar(int idCompraProd) {
        String sql = "DELETE FROM compra_prod WHERE id_compra_prod=?";
        try (Connection conn = SQLiteConnection.connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idCompraProd);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao deletar compra_prod", e);
        }
    }

    @Override
    public Optional<CompraProd> buscarPorId(int idCompraProd) {
        String sql = "SELECT * FROM compra_prod WHERE id_compra_prod=?";
        try (Connection conn = SQLiteConnection.connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idCompraProd);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return Optional.of(map(rs));
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar compra_prod por ID", e);
        }
        return Optional.empty();
    }

    @Override
    public List<CompraProd> listarTodos() {
        String sql = "SELECT * FROM compra_prod ORDER BY id_compra_prod DESC";
        List<CompraProd> lista = new ArrayList<>();
        try (Connection conn = SQLiteConnection.connect();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) lista.add(map(rs));
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar compra_prod", e);
        }
        return lista;
    }

    @Override
    public List<CompraProd> listarPorFornecedor(int fornecedorId) {
        String sql = "SELECT * FROM compra_prod WHERE fornecedor=?";
        List<CompraProd> lista = new ArrayList<>();
        try (Connection conn = SQLiteConnection.connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, fornecedorId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) lista.add(map(rs));
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar compra_prod por fornecedor", e);
        }
        return lista;
    }

    private CompraProd map(ResultSet rs) throws SQLException {
        CompraProd c = new CompraProd();
        c.setIdCompraProd(rs.getInt("id_compra_prod"));
        c.setDataCompra(rs.getString("data_compra"));
        c.setFornecedorId(rs.getInt("fornecedor"));
        c.setTotal(rs.getDouble("total"));
        c.setFormaPagamento(rs.getString("forma_pagamento"));
        c.setParcelas(rs.getInt("parcelas"));
        c.setValorParcelas(rs.getDouble("valor_parcelas"));
        c.setStatus(rs.getString("status"));
        c.setObservacao(rs.getBytes("observacao"));
        return c;
    }
}