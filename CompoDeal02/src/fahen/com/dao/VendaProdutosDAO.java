package fahen.com.dao;

import java.util.List;
import java.util.Optional;

import fahen.com.model.VendaProdutos;

public interface VendaProdutosDAO {
    void inserir(VendaProdutos item);
    void atualizar(VendaProdutos item);
    void deletar(int idVendaProd);
    Optional<VendaProdutos> buscarPorId(int idVendaProd);
    List<VendaProdutos> listarTodos();
    List<VendaProdutos> listarPorVenda(int vendaId);
    List<VendaProdutos> listarPorProduto(int produtoId);
}