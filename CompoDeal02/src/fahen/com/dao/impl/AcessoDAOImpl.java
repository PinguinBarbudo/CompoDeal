package fahen.com.dao.impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import fahen.com.dao.AcessoDAO;
import fahen.com.model.Acesso;
import fahen.com.connection.SQLiteConnection;

public class AcessoDAOImpl implements AcessoDAO {

    @Override
    public void inserir(Acesso acesso) {
        String sql = "INSERT INTO acessos (login, senha, ultimo_acesso) VALUES (?, ?, ?)";
        try (Connection conn = SQLiteConnection.connect();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, acesso.getLogin());
            ps.setString(2, acesso.getSenha());
            ps.setString(3, acesso.getUltimoAcesso());
            ps.executeUpdate();

            ResultSet keys = ps.getGeneratedKeys();
            if (keys.next()) acesso.setIdAcesso(keys.getInt(1));
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao inserir acesso", e);
        }
    }

    @Override
    public void atualizar(Acesso acesso) {
        String sql = "UPDATE acessos SET login=?, senha=?, ultimo_acesso=? WHERE id_acesso=?";
        try (Connection conn = SQLiteConnection.connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, acesso.getLogin());
            ps.setString(2, acesso.getSenha());
            ps.setString(3, acesso.getUltimoAcesso());
            ps.setInt(4, acesso.getIdAcesso());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao atualizar acesso", e);
        }
    }

    @Override
    public void deletar(int idAcesso) {
        String sql = "DELETE FROM acessos WHERE id_acesso=?";
        try (Connection conn = SQLiteConnection.connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idAcesso);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao deletar acesso", e);
        }
    }

    @Override
    public Optional<Acesso> buscarPorId(int idAcesso) {
        String sql = "SELECT * FROM acessos WHERE id_acesso=?";
        try (Connection conn = SQLiteConnection.connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idAcesso);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return Optional.of(map(rs));
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar acesso por ID", e);
        }
        return Optional.empty();
    }

    @Override
    public Optional<Acesso> buscarPorLogin(String login) {
        String sql = "SELECT * FROM acessos WHERE login=?";
        try (Connection conn = SQLiteConnection.connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, login);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return Optional.of(map(rs));
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar acesso por login", e);
        }
        return Optional.empty();
    }

    @Override
    public List<Acesso> listarTodos() {
        String sql = "SELECT * FROM acessos ORDER BY id_acesso DESC";
        List<Acesso> lista = new ArrayList<>();
        try (Connection conn = SQLiteConnection.connect();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) lista.add(map(rs));
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar acessos", e);
        }
        return lista;
    }

    private Acesso map(ResultSet rs) throws SQLException {
        Acesso a = new Acesso();
        a.setIdAcesso(rs.getInt("id_acesso"));
        a.setLogin(rs.getString("login"));
        a.setSenha(rs.getString("senha"));
        a.setUltimoAcesso(rs.getString("ultimo_acesso"));
        return a;
    }
}