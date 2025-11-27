package fahen.com.dao;

import java.util.List;
import java.util.Optional;

import fahen.com.model.InsumoProduto;

public interface InsumoProdutoDAO {
    void inserir(InsumoProduto insumoProduto);
    void atualizar(InsumoProduto insumoProduto);
    void deletar(int idInsProd);
    Optional<InsumoProduto> buscarPorId(int idInsProd);
    List<InsumoProduto> listarTodos();
    List<InsumoProduto> listarPorProduto(int produtoId);
    List<InsumoProduto> listarPorInsumo(int insumoId);
}