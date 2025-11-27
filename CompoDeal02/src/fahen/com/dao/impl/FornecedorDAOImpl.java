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
import fahen.com.dao.FornecedorDAO;
import fahen.com.model.Fornecedor;

public class FornecedorDAOImpl implements FornecedorDAO {

    @Override
    public void inserir(Fornecedor fornecedor) {
        String sql = "INSERT INTO fornecedor (fornecedor, telefone, email, endereco, data_cadastro) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = SQLiteConnection.connect();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, fornecedor.getFornecedor());
            ps.setString(2, fornecedor.getTelefone());
            ps.setString(3, fornecedor.getEmail());
            ps.setString(4, fornecedor.getEndereco());
            ps.setString(5, fornecedor.getDataCadastro());
            ps.executeUpdate();

            ResultSet keys = ps.getGeneratedKeys();
            if (keys.next()) fornecedor.setId(keys.getInt(1));
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao inserir fornecedor", e);
        }
    }

    @Override
    public void atualizar(Fornecedor fornecedor) {
        String sql = "UPDATE fornecedor SET fornecedor=?, telefone=?, email=?, endereco=?, data_cadastro=? WHERE id=?";
        try (Connection conn = SQLiteConnection.connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, fornecedor.getFornecedor());
            ps.setString(2, fornecedor.getTelefone());
            ps.setString(3, fornecedor.getEmail());
            ps.setString(4, fornecedor.getEndereco());
            ps.setString(5, fornecedor.getDataCadastro());
            ps.setInt(6, fornecedor.getId());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao atualizar fornecedor", e);
        }
    }

    @Override
    public void deletar(int id) {
        String sql = "DELETE FROM fornecedor WHERE id=?";
        try (Connection conn = SQLiteConnection.connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao deletar fornecedor", e);
        }
    }

    @Override
    public Optional<Fornecedor> buscarPorId(int id) {
        String sql = "SELECT * FROM fornecedor WHERE id=?";
        try (Connection conn = SQLiteConnection.connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return Optional.of(map(rs));
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar fornecedor por ID", e);
        }
        return Optional.empty();
    }

    @Override
    public List<Fornecedor> listarTodos() {
        String sql = "SELECT * FROM fornecedor ORDER BY id DESC";
        List<Fornecedor> lista = new ArrayList<>();
        try (Connection conn = SQLiteConnection.connect();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) lista.add(map(rs));
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar fornecedores", e);
        }
        return lista;
    }

    private Fornecedor map(ResultSet rs) throws SQLException {
        Fornecedor f = new Fornecedor();
        f.setId(rs.getInt("id"));
        f.setFornecedor(rs.getString("fornecedor"));
        f.setTelefone(rs.getString("telefone"));
        f.setEmail(rs.getString("email"));
        f.setEndereco(rs.getString("endereco"));
        f.setDataCadastro(rs.getString("data_cadastro"));
        return f;
    }
}