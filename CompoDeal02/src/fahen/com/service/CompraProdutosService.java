package fahen.com.service;

import java.util.List;

import fahen.com.dao.CompraProdutosDAO;
import fahen.com.model.CompraProdutos;

public class CompraProdutosService {
    private final CompraProdutosDAO dao;

    public CompraProdutosService(CompraProdutosDAO dao) {
        this.dao = dao;
    }

    public void salvar(CompraProdutos item) {
        if (item.getIdCompraProdt() == null) {
            dao.inserir(item);
        } else {
            dao.atualizar(item);
        }
    }

    public void excluir(int idCompraProdt) { dao.deletar(idCompraProdt); }

    public CompraProdutos buscar(int idCompraProdt) { return dao.buscarPorId(idCompraProdt).orElse(null); }

    public List<CompraProdutos> listar() { return dao.listarTodos(); }

    public List<CompraProdutos> listarPorCompra(int compraId) { return dao.listarPorCompra(compraId); }

    public List<CompraProdutos> listarPorProduto(int produtoId) { return dao.listarPorProduto(produtoId); }
}