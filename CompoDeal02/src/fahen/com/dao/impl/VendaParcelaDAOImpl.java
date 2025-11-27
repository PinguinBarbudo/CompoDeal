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
import fahen.com.dao.VendaParcelaDAO;
import fahen.com.model.VendaParcela;

public class VendaParcelaDAOImpl implements VendaParcelaDAO {

    @Override
    public void inserir(VendaParcela parcela) {
        String sql = "INSERT INTO venda_parcela (venda, valor_parcela, num_parcela, data_pagamento, status) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = SQLiteConnection.connect();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, parcela.getVendaId());
            ps.setDouble(2, parcela.getValorParcela());
            ps.setInt(3, parcela.getNumParcela());
            ps.setString(4, parcela.getDataPagamento());
            ps.setString(5, parcela.getStatus());
            ps.executeUpdate();

            ResultSet keys = ps.getGeneratedKeys();
            if (keys.next()) parcela.setIdParcela(keys.getInt(1));
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao inserir venda_parcela", e);
        }
    }

    @Override
    public void atualizar(VendaParcela parcela) {
        String sql = "UPDATE venda_parcela SET venda=?, valor_parcela=?, num_parcela=?, data_pagamento=?, status=? WHERE id_parcela=?";
        try (Connection conn = SQLiteConnection.connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, parcela.getVendaId());
            ps.setDouble(2, parcela.getValorParcela());
            ps.setInt(3, parcela.getNumParcela());
            ps.setString(4, parcela.getDataPagamento());
            ps.setString(5, parcela.getStatus());
            ps.setInt(6, parcela.getIdParcela());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao atualizar venda_parcela", e);
        }
    }

    @Override
    public void deletar(int idParcela) {
        String sql = "DELETE FROM venda_parcela WHERE id_parcela=?";
        try (Connection conn = SQLiteConnection.connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idParcela);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao deletar venda_parcela", e);
        }
    }

    @Override
    public Optional<VendaParcela> buscarPorId(int idParcela) {
        String sql = "SELECT * FROM venda_parcela WHERE id_parcela=?";
        try (Connection conn = SQLiteConnection.connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idParcela);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return Optional.of(map(rs));
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar venda_parcela por ID", e);
        }
        return Optional.empty();
    }

    @Override
    public List<VendaParcela> listarTodos() {
        String sql = "SELECT * FROM venda_parcela ORDER BY id_parcela DESC";
        List<VendaParcela> lista = new ArrayList<>();
        try (Connection conn = SQLiteConnection.connect();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) lista.add(map(rs));
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar venda_parcela", e);
        }
        return lista;
    }

    @Override
    public List<VendaParcela> listarPorVenda(int vendaId) {
        String sql = "SELECT * FROM venda_parcela WHERE venda=?";
        List<VendaParcela> lista = new ArrayList<>();
        try (Connection conn = SQLiteConnection.connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, vendaId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) lista.add(map(rs));
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar parcelas por venda", e);
        }
        return lista;
    }

    private VendaParcela map(ResultSet rs) throws SQLException {
        VendaParcela p = new VendaParcela();
        p.setIdParcela(rs.getInt("id_parcela"));
        p.setVendaId(rs.getInt("venda"));
        p.setValorParcela(rs.getDouble("valor_parcela"));
        p.setNumParcela(rs.getInt("num_parcela"));
        p.setDataPagamento(rs.getString("data_pagamento"));
        p.setStatus(rs.getString("status"));
        return p;
    }
}