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
import fahen.com.dao.EncomendaDAO;
import fahen.com.model.Encomenda;

public class EncomendaDAOImpl implements EncomendaDAO {

    @Override
    public void inserir(Encomenda encomenda) {
        String sql = "INSERT INTO encomenda (cliente, data_encomenda, vlr_encomenda, status, data_entrega) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = SQLiteConnection.connect();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, encomenda.getClienteId());
            ps.setString(2, encomenda.getDataEncomenda());
            ps.setDouble(3, encomenda.getVlrEncomenda());
            ps.setString(4, encomenda.getStatus());
            ps.setString(5, encomenda.getDataEntrega());
            ps.executeUpdate();

            ResultSet keys = ps.getGeneratedKeys();
            if (keys.next()) encomenda.setIdEncomenda(keys.getInt(1));
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao inserir encomenda", e);
        }
    }

    @Override
    public void atualizar(Encomenda encomenda) {
        String sql = "UPDATE encomenda SET cliente=?, data_encomenda=?, vlr_encomenda=?, status=?, data_entrega=? WHERE id_encomenda=?";
        try (Connection conn = SQLiteConnection.connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, encomenda.getClienteId());
            ps.setString(2, encomenda.getDataEncomenda());
            ps.setDouble(3, encomenda.getVlrEncomenda());
            ps.setString(4, encomenda.getStatus());
            ps.setString(5, encomenda.getDataEntrega());
            ps.setInt(6, encomenda.getIdEncomenda());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao atualizar encomenda", e);
        }
    }

    @Override
    public void deletar(int idEncomenda) {
        String sql = "DELETE FROM encomenda WHERE id_encomenda=?";
        try (Connection conn = SQLiteConnection.connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idEncomenda);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao deletar encomenda", e);
        }
    }

    @Override
    public Optional<Encomenda> buscarPorId(int idEncomenda) {
        String sql = "SELECT * FROM encomenda WHERE id_encomenda=?";
        try (Connection conn = SQLiteConnection.connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idEncomenda);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return Optional.of(map(rs));
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar encomenda por ID", e);
        }
        return Optional.empty();
    }

    @Override
    public List<Encomenda> listarTodos() {
        String sql = "SELECT * FROM encomenda ORDER BY id_encomenda DESC";
        List<Encomenda> lista = new ArrayList<>();
        try (Connection conn = SQLiteConnection.connect();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) lista.add(map(rs));
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar encomendas", e);
        }
        return lista;
    }

    @Override
    public List<Encomenda> listarPorCliente(int clienteId) {
        String sql = "SELECT * FROM encomenda WHERE cliente=?";
        List<Encomenda> lista = new ArrayList<>();
        try (Connection conn = SQLiteConnection.connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, clienteId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) lista.add(map(rs));
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar encomendas por cliente", e);
        }
        return lista;
    }

    private Encomenda map(ResultSet rs) throws SQLException {
        Encomenda e = new Encomenda();
        e.setIdEncomenda(rs.getInt("id_encomenda"));
        e.setClienteId(rs.getInt("cliente"));
        e.setDataEncomenda(rs.getString("data_encomenda"));
        e.setVlrEncomenda(rs.getDouble("vlr_encomenda"));
        e.setStatus(rs.getString("status"));
        e.setDataEntrega(rs.getString("data_entrega"));
        return e;
    }
}