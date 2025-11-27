package fahen.com.dao;

import java.util.List;
import java.util.Optional;

import fahen.com.model.Acesso;

public interface AcessoDAO {
    void inserir(Acesso acesso);
    void atualizar(Acesso acesso);
    void deletar(int idAcesso);
    Optional<Acesso> buscarPorId(int idAcesso);
    Optional<Acesso> buscarPorLogin(String login);
    List<Acesso> listarTodos();
}