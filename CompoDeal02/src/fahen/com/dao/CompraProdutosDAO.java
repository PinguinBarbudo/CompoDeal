package fahen.com.dao;

import java.util.List;
import java.util.Optional;

import fahen.com.model.CompraProdutos;

public interface CompraProdutosDAO {
    void inserir(CompraProdutos item);
    void atualizar(CompraProdutos item);
    void deletar(int idCompraProdt);
    Optional<CompraProdutos> buscarPorId(int idCompraProdt);
    List<CompraProdutos> listarTodos();
    List<CompraProdutos> listarPorCompra(int compraId);
    List<CompraProdutos> listarPorProduto(int produtoId);
}