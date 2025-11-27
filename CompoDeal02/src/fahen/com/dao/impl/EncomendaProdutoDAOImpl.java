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
import fahen.com.dao.EncomendaProdutoDAO;
import fahen.com.model.EncomendaProduto;

public class EncomendaProdutoDAOImpl implements EncomendaProdutoDAO {

    @Override
    public void inserir(EncomendaProduto ep) {
        String sql = "INSERT INTO encomenda_produto (encomenda, produto, vlr_unitario, quantidade, vlr_total) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = SQLiteConnection.connect();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, ep.getEncomendaId());
            ps.setInt(2, ep.getProdutoId());
            ps.setDouble(3, ep.getVlrUnitario());
            ps.setInt(4, ep.getQuantidade());
            ps.setDouble(5, ep.getVlrTotal());
            ps.executeUpdate();

            ResultSet keys = ps.getGeneratedKeys();
            if (keys.next()) ep.setIdEncoProd(keys.getInt(1));
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao inserir encomenda_produto", e);
        }
    }

    @Override
    public void atualizar(EncomendaProduto ep) {
        String sql = "UPDATE encomenda_produto SET encomenda=?, produto=?, vlr_unitario=?, quantidade=?, vlr_total=? WHERE id_enco_prod=?";
        try (Connection conn = SQLiteConnection.connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, ep.getEncomendaId());
            ps.setInt(2, ep.getProdutoId());
            ps.setDouble(3, ep.getVlrUnitario());
            ps.setInt(4, ep.getQuantidade());
            ps.setDouble(5, ep.getVlrTotal());
            ps.setInt(6, ep.getIdEncoProd());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao atualizar encomenda_produto", e);
        }
    }

    @Override
    public void deletar(int idEncoProd) {
        String sql = "DELETE FROM encomenda_produto WHERE id_enco_prod=?";
        try (Connection conn = SQLiteConnection.connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idEncoProd);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao deletar encomenda_produto", e);
        }
    }

    @Override
    public Optional<EncomendaProduto> buscarPorId(int idEncoProd) {
        String sql = "SELECT * FROM encomenda_produto WHERE id_enco_prod=?";
        try (Connection conn = SQLiteConnection.connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idEncoProd);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return Optional.of(map(rs));
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar encomenda_produto por ID", e);
        }
        return Optional.empty();
    }

    @Override
    public List<EncomendaProduto> listarTodos() {
        String sql = "SELECT * FROM encomenda_produto ORDER BY id_enco_prod DESC";
        List<EncomendaProduto> lista = new ArrayList<>();
        try (Connection conn = SQLiteConnection.connect();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) lista.add(map(rs));
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar encomenda_produto", e);
        }
        return lista;
    }

    @Override
    public List<EncomendaProduto> listarPorEncomenda(int encomendaId) {
        String sql = "SELECT * FROM encomenda_produto WHERE encomenda=?";
        List<EncomendaProduto> lista = new ArrayList<>();
        try (Connection conn = SQLiteConnection.connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, encomendaId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) lista.add(map(rs));
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar encomenda_produto por encomenda", e);
        }
        return lista;
    }

    @Override
    public List<EncomendaProduto> listarPorProduto(int produtoId) {
        String sql = "SELECT * FROM encomenda_produto WHERE produto=?";
        List<EncomendaProduto> lista = new ArrayList<>();
        try (Connection conn = SQLiteConnection.connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, produtoId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) lista.add(map(rs));
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar encomenda_produto por produto", e);
        }
        return lista;
    }

    private EncomendaProduto map(ResultSet rs) throws SQLException {
        EncomendaProduto ep = new EncomendaProduto();
        ep.setIdEncoProd(rs.getInt("id_enco_prod"));
        ep.setEncomendaId(rs.getInt("encomenda"));
        ep.setProdutoId(rs.getInt("produto"));
        ep.setVlrUnitario(rs.getDouble("vlr_unitario"));
        ep.setQuantidade(rs.getInt("quantidade"));
        ep.setVlrTotal(rs.getDouble("vlr_total"));
        return ep;
    }
}