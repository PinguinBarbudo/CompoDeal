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
import fahen.com.dao.VendaProdutosDAO;
import fahen.com.model.VendaProdutos;

public class VendaProdutosDAOImpl implements VendaProdutosDAO {

    @Override
    public void inserir(VendaProdutos item) {
        String sql = "INSERT INTO venda_produtos (venda, produto, valor_unitario, quantidade, total) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = SQLiteConnection.connect();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, item.getVendaId());
            ps.setInt(2, item.getProdutoId());
            ps.setDouble(3, item.getValorUnitario());
            ps.setInt(4, item.getQuantidade());
            ps.setDouble(5, item.getTotal());
            ps.executeUpdate();

            ResultSet keys = ps.getGeneratedKeys();
            if (keys.next()) item.setIdVendaProd(keys.getInt(1));
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao inserir venda_produtos", e);
        }
    }

    @Override
    public void atualizar(VendaProdutos item) {
        String sql = "UPDATE venda_produtos SET venda=?, produto=?, valor_unitario=?, quantidade=?, total=? WHERE id_venda_prod=?";
        try (Connection conn = SQLiteConnection.connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, item.getVendaId());
            ps.setInt(2, item.getProdutoId());
            ps.setDouble(3, item.getValorUnitario());
            ps.setInt(4, item.getQuantidade());
            ps.setDouble(5, item.getTotal());
            ps.setInt(6, item.getIdVendaProd());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao atualizar venda_produtos", e);
        }
    }

    @Override
    public void deletar(int idVendaProd) {
        String sql = "DELETE FROM venda_produtos WHERE id_venda_prod=?";
        try (Connection conn = SQLiteConnection.connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idVendaProd);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao deletar venda_produtos", e);
        }
    }

    @Override
    public Optional<VendaProdutos> buscarPorId(int idVendaProd) {
        String sql = "SELECT * FROM venda_produtos WHERE id_venda_prod=?";
        try (Connection conn = SQLiteConnection.connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idVendaProd);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return Optional.of(map(rs));
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar venda_produtos por ID", e);
        }
        return Optional.empty();
    }

    @Override
    public List<VendaProdutos> listarTodos() {
        String sql = "SELECT * FROM venda_produtos ORDER BY id_venda_prod DESC";
        List<VendaProdutos> lista = new ArrayList<>();
        try (Connection conn = SQLiteConnection.connect();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) lista.add(map(rs));
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar venda_produtos", e);
        }
        return lista;
    }

    @Override
    public List<VendaProdutos> listarPorVenda(int vendaId) {
        String sql = "SELECT * FROM venda_produtos WHERE venda=?";
        List<VendaProdutos> lista = new ArrayList<>();
        try (Connection conn = SQLiteConnection.connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, vendaId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) lista.add(map(rs));
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar venda_produtos por venda", e);
        }
        return lista;
    }

    @Override
    public List<VendaProdutos> listarPorProduto(int produtoId) {
        String sql = "SELECT * FROM venda_produtos WHERE produto=?";
        List<VendaProdutos> lista = new ArrayList<>();
        try (Connection conn = SQLiteConnection.connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, produtoId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) lista.add(map(rs));
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar venda_produtos por produto", e);
        }
        return lista;
    }

    private VendaProdutos map(ResultSet rs) throws SQLException {
        VendaProdutos item = new VendaProdutos();
        item.setIdVendaProd(rs.getInt("id_venda_prod"));
        item.setVendaId(rs.getInt("venda"));
        item.setProdutoId(rs.getInt("produto"));
        item.setValorUnitario(rs.getDouble("valor_unitario"));
        item.setQuantidade(rs.getInt("quantidade"));
        item.setTotal(rs.getDouble("total"));
        return item;
    }
}