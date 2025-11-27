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
import fahen.com.dao.LojaDAO;
import fahen.com.model.Loja;

public class LojaDAOImpl implements LojaDAO {

    @Override
    public void inserir(Loja item) {
        String sql = "INSERT INTO loja (produto, qtd_disponivel, vlr_venda, qtd_critica) VALUES (?, ?, ?, ?)";
        try (Connection conn = SQLiteConnection.connect();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, item.getProdutoId());
            ps.setInt(2, item.getQtdDisponivel());
            ps.setDouble(3, item.getVlrVenda());
            ps.setInt(4, item.getQtdCritica());
            ps.executeUpdate();

            ResultSet keys = ps.getGeneratedKeys();
            if (keys.next()) item.setIdItem(keys.getInt(1));
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao inserir item na loja", e);
        }
    }

    @Override
    public void atualizar(Loja item) {
        String sql = "UPDATE loja SET produto=?, qtd_disponivel=?, vlr_venda=?, qtd_critica=? WHERE id_item=?";
        try (Connection conn = SQLiteConnection.connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, item.getProdutoId());
            ps.setInt(2, item.getQtdDisponivel());
            ps.setDouble(3, item.getVlrVenda());
            ps.setInt(4, item.getQtdCritica());
            ps.setInt(5, item.getIdItem());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao atualizar item na loja", e);
        }
    }

    @Override
    public void deletar(int idItem) {
        String sql = "DELETE FROM loja WHERE id_item=?";
        try (Connection conn = SQLiteConnection.connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idItem);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao deletar item da loja", e);
        }
    }

    @Override
    public Optional<Loja> buscarPorId(int idItem) {
        String sql = "SELECT * FROM loja WHERE id_item=?";
        try (Connection conn = SQLiteConnection.connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idItem);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return Optional.of(map(rs));
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar item da loja por ID", e);
        }
        return Optional.empty();
    }

    @Override
    public List<Loja> listarTodos() {
        String sql = "SELECT * FROM loja ORDER BY id_item DESC";
        List<Loja> lista = new ArrayList<>();
        try (Connection conn = SQLiteConnection.connect();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) lista.add(map(rs));
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar itens da loja", e);
        }
        return lista;
    }

    @Override
    public List<Loja> listarPorProduto(int produtoId) {
        String sql = "SELECT * FROM loja WHERE produto=?";
        List<Loja> lista = new ArrayList<>();
        try (Connection conn = SQLiteConnection.connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, produtoId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) lista.add(map(rs));
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar itens da loja por produto", e);
        }
        return lista;
    }

    private Loja map(ResultSet rs) throws SQLException {
        Loja l = new Loja();
        l.setIdItem(rs.getInt("id_item"));
        l.setProdutoId(rs.getInt("produto"));
        l.setQtdDisponivel(rs.getInt("qtd_disponivel"));
        l.setVlrVenda(rs.getDouble("vlr_venda"));
        l.setQtdCritica(rs.getInt("qtd_critica"));
        return l;
    }
}