package fahen.com.dao;

import java.util.List;
import java.util.Optional;

import fahen.com.model.EncomendaProduto;

public interface EncomendaProdutoDAO {
    void inserir(EncomendaProduto encomendaProduto);
    void atualizar(EncomendaProduto encomendaProduto);
    void deletar(int idEncoProd);
    Optional<EncomendaProduto> buscarPorId(int idEncoProd);
    List<EncomendaProduto> listarTodos();
    List<EncomendaProduto> listarPorEncomenda(int encomendaId);
    List<EncomendaProduto> listarPorProduto(int produtoId);
}