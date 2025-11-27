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
import fahen.com.dao.VendaDAO;
import fahen.com.model.Venda;

public class VendaDAOImpl implements VendaDAO {

    @Override
    public void inserir(Venda venda) {
        String sql = "INSERT INTO venda (cliente, status, data_venda, total, forma_pagamento, parcelas, valor_parcelas, observacao) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = SQLiteConnection.connect();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, venda.getClienteId());
            ps.setString(2, venda.getStatus());
            ps.setString(3, venda.getDataVenda());
            ps.setDouble(4, venda.getTotal());
            ps.setInt(5, venda.getFormaPagamentoId());
            ps.setInt(6, venda.getParcelas());
            ps.setDouble(7, venda.getValorParcelas());
            ps.setBytes(8, venda.getObservacao());
            ps.executeUpdate();

            ResultSet keys = ps.getGeneratedKeys();
            if (keys.next()) venda.setIdVenda(keys.getInt(1));
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao inserir venda", e);
        }
    }

    @Override
    public void atualizar(Venda venda) {
        String sql = "UPDATE venda SET cliente=?, status=?, data_venda=?, total=?, forma_pagamento=?, parcelas=?, valor_parcelas=?, observacao=? WHERE id_venda=?";
        try (Connection conn = SQLiteConnection.connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, venda.getClienteId());
            ps.setString(2, venda.getStatus());
            ps.setString(3, venda.getDataVenda());
            ps.setDouble(4, venda.getTotal());
            ps.setInt(5, venda.getFormaPagamentoId());
            ps.setInt(6, venda.getParcelas());
            ps.setDouble(7, venda.getValorParcelas());
            ps.setBytes(8, venda.getObservacao());
            ps.setInt(9, venda.getIdVenda());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao atualizar venda", e);
        }
    }

    @Override
    public void deletar(int idVenda) {
        String sql = "DELETE FROM venda WHERE id_venda=?";
        try (Connection conn = SQLiteConnection.connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idVenda);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao deletar venda", e);
        }
    }

    @Override
    public Optional<Venda> buscarPorId(int idVenda) {
        String sql = "SELECT * FROM venda WHERE id_venda=?";
        try (Connection conn = SQLiteConnection.connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idVenda);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return Optional.of(map(rs));
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar venda por ID", e);
        }
        return Optional.empty();
    }

    @Override
    public List<Venda> listarTodos() {
        String sql = "SELECT * FROM venda ORDER BY id_venda DESC";
        List<Venda> lista = new ArrayList<>();
        try (Connection conn = SQLiteConnection.connect();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) lista.add(map(rs));
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar vendas", e);
        }
        return lista;
    }

    @Override
    public List<Venda> listarPorCliente(int clienteId) {
        String sql = "SELECT * FROM venda WHERE cliente=?";
        List<Venda> lista = new ArrayList<>();
        try (Connection conn = SQLiteConnection.connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, clienteId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) lista.add(map(rs));
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar vendas por cliente", e);
        }
        return lista;
    }

    private Venda map(ResultSet rs) throws SQLException {
        Venda v = new Venda();
        v.setIdVenda(rs.getInt("id_venda"));
        v.setClienteId(rs.getInt("cliente"));
        v.setStatus(rs.getString("status"));
        v.setDataVenda(rs.getString("data_venda"));
        v.setTotal(rs.getDouble("total"));
        v.setFormaPagamentoId(rs.getInt("forma_pagamento"));
        v.setParcelas(rs.getInt("parcelas"));
        v.setValorParcelas(rs.getDouble("valor_parcelas"));
        v.setObservacao(rs.getBytes("observacao"));
        return v;
    }
}