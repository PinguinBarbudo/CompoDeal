package fahen.com.dao;

import java.util.List;
import java.util.Optional;

import fahen.com.model.Loja;

public interface LojaDAO {
    void inserir(Loja item);
    void atualizar(Loja item);
    void deletar(int idItem);
    Optional<Loja> buscarPorId(int idItem);
    List<Loja> listarTodos();
    List<Loja> listarPorProduto(int produtoId);
}