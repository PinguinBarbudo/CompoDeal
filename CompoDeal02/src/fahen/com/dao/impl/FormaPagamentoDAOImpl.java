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
import fahen.com.dao.FormaPagamentoDAO;
import fahen.com.model.FormaPagamento;

public class FormaPagamentoDAOImpl implements FormaPagamentoDAO {

    @Override
    public void inserir(FormaPagamento formaPagamento) {
        String sql = "INSERT INTO forma_pagamento (forma, tipo) VALUES (?, ?)";
        try (Connection conn = SQLiteConnection.connect();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, formaPagamento.getForma());
            ps.setString(2, formaPagamento.getTipo());
            ps.executeUpdate();

            ResultSet keys = ps.getGeneratedKeys();
            if (keys.next()) formaPagamento.setIdForma(keys.getInt(1));
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao inserir forma de pagamento", e);
        }
    }

    @Override
    public void atualizar(FormaPagamento formaPagamento) {
        String sql = "UPDATE forma_pagamento SET forma=?, tipo=? WHERE id_forma=?";
        try (Connection conn = SQLiteConnection.connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, formaPagamento.getForma());
            ps.setString(2, formaPagamento.getTipo());
            ps.setInt(3, formaPagamento.getIdForma());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao atualizar forma de pagamento", e);
        }
    }

    @Override
    public void deletar(int idForma) {
        String sql = "DELETE FROM forma_pagamento WHERE id_forma=?";
        try (Connection conn = SQLiteConnection.connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idForma);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao deletar forma de pagamento", e);
        }
    }

    @Override
    public Optional<FormaPagamento> buscarPorId(int idForma) {
        String sql = "SELECT * FROM forma_pagamento WHERE id_forma=?";
        try (Connection conn = SQLiteConnection.connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idForma);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return Optional.of(map(rs));
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar forma de pagamento por ID", e);
        }
        return Optional.empty();
    }

    @Override
    public List<FormaPagamento> listarTodos() {
        String sql = "SELECT * FROM forma_pagamento ORDER BY id_forma DESC";
        List<FormaPagamento> lista = new ArrayList<>();
        try (Connection conn = SQLiteConnection.connect();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) lista.add(map(rs));
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar formas de pagamento", e);
        }
        return lista;
    }

    private FormaPagamento map(ResultSet rs) throws SQLException {
        FormaPagamento fp = new FormaPagamento();
        fp.setIdForma(rs.getInt("id_forma"));
        fp.setForma(rs.getString("forma"));
        fp.setTipo(rs.getString("tipo"));
        return fp;
    }
}