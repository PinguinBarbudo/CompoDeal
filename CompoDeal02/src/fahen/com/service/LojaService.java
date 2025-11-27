package fahen.com.service;

import java.util.List;

import fahen.com.dao.LojaDAO;
import fahen.com.model.Loja;

public class LojaService {
    private final LojaDAO dao;

    public LojaService(LojaDAO dao) {
        this.dao = dao;
    }

    public void salvar(Loja item) {
        if (item.getIdItem() == null) {
            dao.inserir(item);
        } else {
            dao.atualizar(item);
        }
    }

    public void excluir(int idItem) { dao.deletar(idItem); }

    public Loja buscar(int idItem) { return dao.buscarPorId(idItem).orElse(null); }

    public List<Loja> listar() { return dao.listarTodos(); }

    public List<Loja> listarPorProduto(int produtoId) { return dao.listarPorProduto(produtoId); }
}