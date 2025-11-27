package fahen.com.dao;

import java.util.List;
import java.util.Optional;

import fahen.com.model.Produto;

public interface ProdutoDAO {
    void inserir(Produto produto);
    void atualizar(Produto produto);
    void deletar(int idProduto);
    Optional<Produto> buscarPorId(int idProduto);
    List<Produto> listarTodos();
}