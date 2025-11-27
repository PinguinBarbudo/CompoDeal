package fahen.com.service;

import java.util.List;

import fahen.com.dao.ProdutoDAO;
import fahen.com.model.Produto;

public class ProdutoService {
    private final ProdutoDAO dao;

    public ProdutoService(ProdutoDAO dao) {
        this.dao = dao;
    }

    public void salvar(Produto produto) {
        if (produto.getIdProduto() == null) {
            dao.inserir(produto);
        } else {
            dao.atualizar(produto);
        }
    }

    public void excluir(int idProduto) { dao.deletar(idProduto); }

    public Produto buscar(int idProduto) { return dao.buscarPorId(idProduto).orElse(null); }

    public List<Produto> listar() { return dao.listarTodos(); }
}