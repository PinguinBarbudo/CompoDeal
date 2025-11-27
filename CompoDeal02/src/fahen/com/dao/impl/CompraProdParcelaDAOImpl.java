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
import fahen.com.dao.CompraProdParcelaDAO;
import fahen.com.model.CompraProdParcela;

public class CompraProdParcelaDAOImpl implements CompraProdParcelaDAO {

    @Override
    public void inserir(CompraProdParcela parcela) {
        String sql = "INSERT INTO compra_prod_parcela (compra_prod, valor_parcela, num_parcela, data_pagamento, status) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = SQLiteConnection.connect();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, parcela.getCompraProdId());
            ps.setDouble(2, parcela.getValorParcela());
            ps.setInt(3, parcela.getNumParcela());
            ps.setString(4, parcela.getDataPagamento());
            ps.setString(5, parcela.getStatus());
            ps.executeUpdate();

            ResultSet keys = ps.getGeneratedKeys();
            if (keys.next()) parcela.setIdParcela(keys.getInt(1));
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao inserir compra_prod_parcela", e);
        }
    }

    @Override
    public void atualizar(CompraProdParcela parcela) {
        String sql = "UPDATE compra_prod_parcela SET compra_prod=?, valor_parcela=?, num_parcela=?, data_pagamento=?, status=? WHERE id_parcela=?";
        try (Connection conn = SQLiteConnection.connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, parcela.getCompraProdId());
            ps.setDouble(2, parcela.getValorParcela());
            ps.setInt(3, parcela.getNumParcela());
            ps.setString(4, parcela.getDataPagamento());
            ps.setString(5, parcela.getStatus());
            ps.setInt(6, parcela.getIdParcela());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao atualizar compra_prod_parcela", e);
        }
    }

    @Override
    public void deletar(int idParcela) {
        String sql = "DELETE FROM compra_prod_parcela WHERE id_parcela=?";
        try (Connection conn = SQLiteConnection.connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idParcela);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao deletar compra_prod_parcela", e);
        }
    }

    @Override
    public Optional<CompraProdParcela> buscarPorId(int idParcela) {
        String sql = "SELECT * FROM compra_prod_parcela WHERE id_parcela=?";
        try (Connection conn = SQLiteConnection.connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idParcela);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return Optional.of(map(rs));
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar compra_prod_parcela por ID", e);
        }
        return Optional.empty();
    }

    @Override
    public List<CompraProdParcela> listarTodos() {
        String sql = "SELECT * FROM compra_prod_parcela ORDER BY id_parcela DESC";
        List<CompraProdParcela> lista = new ArrayList<>();
        try (Connection conn = SQLiteConnection.connect();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) lista.add(map(rs));
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar compra_prod_parcela", e);
        }
        return lista;
    }

    @Override
    public List<CompraProdParcela> listarPorCompra(int compraProdId) {
        String sql = "SELECT * FROM compra_prod_parcela WHERE compra_prod=?";
        List<CompraProdParcela> lista = new ArrayList<>();
        try (Connection conn = SQLiteConnection.connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, compraProdId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) lista.add(map(rs));
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar parcelas por compra_prod", e);
        }
        return lista;
    }

    private CompraProdParcela map(ResultSet rs) throws SQLException {
        CompraProdParcela p = new CompraProdParcela();
        p.setIdParcela(rs.getInt("id_parcela"));
        p.setCompraProdId(rs.getInt("compra_prod"));
        p.setValorParcela(rs.getDouble("valor_parcela"));
        p.setNumParcela(rs.getInt("num_parcela"));
        p.setDataPagamento(rs.getString("data_pagamento"));
        p.setStatus(rs.getString("status"));
        return p;
    }
}