package fahen.com.dao;

import java.util.List;
import java.util.Optional;

import fahen.com.model.Fornecedor;

public interface FornecedorDAO {
    void inserir(Fornecedor fornecedor);
    void atualizar(Fornecedor fornecedor);
    void deletar(int id);
    Optional<Fornecedor> buscarPorId(int id);
    List<Fornecedor> listarTodos();
}