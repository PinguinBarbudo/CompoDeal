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
import fahen.com.dao.ProdutoDAO;
import fahen.com.model.Produto;

public class ProdutoDAOImpl implements ProdutoDAO {

    @Override
    public void inserir(Produto produto) {
        String sql = "INSERT INTO produto (produto, descricao, tipo, tamanho_peso, quantidade_disponivel, custo_extra, custo_insumo, valor_unitario, valor_venda, lucro, status, img_principal) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = SQLiteConnection.connect();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, produto.getProduto());
            ps.setString(2, produto.getDescricao());
            ps.setString(3, produto.getTipo());
            ps.setDouble(4, produto.getTamanhoPeso());
            ps.setInt(5, produto.getQuantidadeDisponivel());
            ps.setDouble(6, produto.getCustoExtra());
            ps.setDouble(7, produto.getCustoInsumo());
            ps.setDouble(8, produto.getValorUnitario());
            ps.setDouble(9, produto.getValorVenda());
            ps.setDouble(10, produto.getLucro());
            ps.setString(11, produto.getStatus());
            ps.setString(12, produto.getImgPrincipal());
            ps.executeUpdate();

            ResultSet keys = ps.getGeneratedKeys();
            if (keys.next()) produto.setIdProduto(keys.getInt(1));
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao inserir produto", e);
        }
    }

    @Override
    public void atualizar(Produto produto) {
        String sql = "UPDATE produto SET produto=?, descricao=?, tipo=?, tamanho_peso=?, quantidade_disponivel=?, custo_extra=?, custo_insumo=?, valor_unitario=?, valor_venda=?, lucro=?, status=?, img_principal=? WHERE id_produto=?";
        try (Connection conn = SQLiteConnection.connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, produto.getProduto());
            ps.setString(2, produto.getDescricao());
            ps.setString(3, produto.getTipo());
            ps.setDouble(4, produto.getTamanhoPeso());
            ps.setInt(5, produto.getQuantidadeDisponivel());
            ps.setDouble(6, produto.getCustoExtra());
            ps.setDouble(7, produto.getCustoInsumo());
            ps.setDouble(8, produto.getValorUnitario());
            ps.setDouble(9, produto.getValorVenda());
            ps.setDouble(10, produto.getLucro());
            ps.setString(11, produto.getStatus());
            ps.setString(12, produto.getImgPrincipal());
            ps.setInt(13, produto.getIdProduto());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao atualizar produto", e);
        }
    }

    @Override
    public void deletar(int idProduto) {
        String sql = "DELETE FROM produto WHERE id_produto=?";
        try (Connection conn = SQLiteConnection.connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idProduto);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao deletar produto", e);
        }
    }

    @Override
    public Optional<Produto> buscarPorId(int idProduto) {
        String sql = "SELECT * FROM produto WHERE id_produto=?";
        try (Connection conn = SQLiteConnection.connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idProduto);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return Optional.of(map(rs));
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar produto por ID", e);
        }
        return Optional.empty();
    }

    @Override
    public List<Produto> listarTodos() {
        String sql = "SELECT * FROM produto ORDER BY id_produto DESC";
        List<Produto> lista = new ArrayList<>();
        try (Connection conn = SQLiteConnection.connect();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) lista.add(map(rs));
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar produtos", e);
        }
        return lista;
    }

    private Produto map(ResultSet rs) throws SQLException {
        Produto p = new Produto();
        p.setIdProduto(rs.getInt("id_produto"));
        p.setProduto(rs.getString("produto"));
        p.setDescricao(rs.getString("descricao"));
        p.setTipo(rs.getString("tipo"));
        p.setTamanhoPeso(rs.getDouble("tamanho_peso"));
        p.setQuantidadeDisponivel(rs.getInt("quantidade_disponivel"));
        p.setCustoExtra(rs.getDouble("custo_extra"));
        p.setCustoInsumo(rs.getDouble("custo_insumo"));
        p.setValorUnitario(rs.getDouble("valor_unitario"));
        p.setValorVenda(rs.getDouble("valor_venda"));
        p.setLucro(rs.getDouble("lucro"));
        p.setStatus(rs.getString("status"));
        p.setImgPrincipal(rs.getString("img_principal"));
        return p;
    }
}