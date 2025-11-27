package fahen.com.service;

import java.util.List;

import fahen.com.dao.InsumoProdutoDAO;
import fahen.com.model.InsumoProduto;

public class InsumoProdutoService {
    private final InsumoProdutoDAO dao;

    public InsumoProdutoService(InsumoProdutoDAO dao) {
        this.dao = dao;
    }

    // Salvar (inserir ou atualizar)
    public void salvar(InsumoProduto insumoProduto) {
        if (insumoProduto.getIdInsProd() == null) {
            dao.inserir(insumoProduto);
        } else {
            dao.atualizar(insumoProduto);
        }
    }

    // Excluir
    public void excluir(int idInsProd) {
        dao.deletar(idInsProd);
    }

    // Buscar por ID
    public InsumoProduto buscar(int idInsProd) {
        return dao.buscarPorId(idInsProd).orElse(null);
    }

    // Listar todos
    public List<InsumoProduto> listarTodos() {
        return dao.listarTodos();
    }

    // Listar por Produto
    public List<InsumoProduto> listarPorProduto(int produtoId) {
        return dao.listarPorProduto(produtoId);
    }

    // Listar por Insumo
    public List<InsumoProduto> listarPorInsumo(int insumoId) {
        return dao.listarPorInsumo(insumoId);
    }
}