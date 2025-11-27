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
import fahen.com.dao.CompraProdutosDAO;
import fahen.com.model.CompraProdutos;

public class CompraProdutosDAOImpl implements CompraProdutosDAO {

    @Override
    public void inserir(CompraProdutos item) {
        String sql = "INSERT INTO compra_produtos (compra, produto, estoque_anterior, quantidade, total, valor_unitario) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = SQLiteConnection.connect();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, item.getCompraId());
            ps.setInt(2, item.getProdutoId());
            ps.setInt(3, item.getEstoqueAnterior());
            ps.setInt(4, item.getQuantidade());
            ps.setDouble(5, item.getTotal());
            ps.setDouble(6, item.getValorUnitario());
            ps.executeUpdate();

            ResultSet keys = ps.getGeneratedKeys();
            if (keys.next()) item.setIdCompraProdt(keys.getInt(1));
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao inserir compra_produtos", e);
        }
    }

    @Override
    public void atualizar(CompraProdutos item) {
        String sql = "UPDATE compra_produtos SET compra=?, produto=?, estoque_anterior=?, quantidade=?, total=?, valor_unitario=? WHERE id_compra_prodt=?";
        try (Connection conn = SQLiteConnection.connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, item.getCompraId());
            ps.setInt(2, item.getProdutoId());
            ps.setInt(3, item.getEstoqueAnterior());
            ps.setInt(4, item.getQuantidade());
            ps.setDouble(5, item.getTotal());
            ps.setDouble(6, item.getValorUnitario());
            ps.setInt(7, item.getIdCompraProdt());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao atualizar compra_produtos", e);
        }
    }

    @Override
    public void deletar(int idCompraProdt) {
        String sql = "DELETE FROM compra_produtos WHERE id_compra_prodt=?";
        try (Connection conn = SQLiteConnection.connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idCompraProdt);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao deletar compra_produtos", e);
        }
    }

    @Override
    public Optional<CompraProdutos> buscarPorId(int idCompraProdt) {
        String sql = "SELECT * FROM compra_produtos WHERE id_compra_prodt=?";
        try (Connection conn = SQLiteConnection.connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idCompraProdt);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return Optional.of(map(rs));
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar compra_produtos por ID", e);
        }
        return Optional.empty();
    }

    @Override
    public List<CompraProdutos> listarTodos() {
        String sql = "SELECT * FROM compra_produtos ORDER BY id_compra_prodt DESC";
        List<CompraProdutos> lista = new ArrayList<>();
        try (Connection conn = SQLiteConnection.connect();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) lista.add(map(rs));
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar compra_produtos", e);
        }
        return lista;
    }

    @Override
    public List<CompraProdutos> listarPorCompra(int compraId) {
        String sql = "SELECT * FROM compra_produtos WHERE compra=?";
        List<CompraProdutos> lista = new ArrayList<>();
        try (Connection conn = SQLiteConnection.connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, compraId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) lista.add(map(rs));
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar compra_produtos por compra", e);
        }
        return lista;
    }

    @Override
    public List<CompraProdutos> listarPorProduto(int produtoId) {
        String sql = "SELECT * FROM compra_produtos WHERE produto=?";
        List<CompraProdutos> lista = new ArrayList<>();
        try (Connection conn = SQLiteConnection.connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, produtoId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) lista.add(map(rs));
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar compra_produtos por produto", e);
        }
        return lista;
    }

    private CompraProdutos map(ResultSet rs) throws SQLException {
        CompraProdutos item = new CompraProdutos();
        item.setIdCompraProdt(rs.getInt("id_compra_prodt"));
        item.setCompraId(rs.getInt("compra"));
        item.setProdutoId(rs.getInt("produto"));
        item.setEstoqueAnterior(rs.getInt("estoque_anterior"));
        item.setQuantidade(rs.getInt("quantidade"));
        item.setTotal(rs.getDouble("total"));
        item.setValorUnitario(rs.getDouble("valor_unitario"));
        return item;
    }
}