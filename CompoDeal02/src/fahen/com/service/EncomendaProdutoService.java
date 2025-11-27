package fahen.com.service;

import java.util.List;

import fahen.com.dao.EncomendaProdutoDAO;
import fahen.com.model.EncomendaProduto;

public class EncomendaProdutoService {
    private final EncomendaProdutoDAO dao;

    public EncomendaProdutoService(EncomendaProdutoDAO dao) {
        this.dao = dao;
    }

    public void salvar(EncomendaProduto ep) {
        if (ep.getIdEncoProd() == null) {
            dao.inserir(ep);
        } else {
            dao.atualizar(ep);
        }
    }

    public void excluir(int idEncoProd) { dao.deletar(idEncoProd); }

    public EncomendaProduto buscar(int idEncoProd) { return dao.buscarPorId(idEncoProd).orElse(null); }

    public List<EncomendaProduto> listarTodos() { return dao.listarTodos(); }

    public List<EncomendaProduto> listarPorEncomenda(int encomendaId) { return dao.listarPorEncomenda(encomendaId); }

    public List<EncomendaProduto> listarPorProduto(int produtoId) { return dao.listarPorProduto(produtoId); }
}