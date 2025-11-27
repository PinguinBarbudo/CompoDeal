package fahen.com.service;

import java.util.List;

import fahen.com.dao.VendaProdutosDAO;
import fahen.com.model.VendaProdutos;

public class VendaProdutosService {
    private final VendaProdutosDAO dao;

    public VendaProdutosService(VendaProdutosDAO dao) {
        this.dao = dao;
    }

    public void salvar(VendaProdutos item) {
        if (item.getIdVendaProd() == null) {
            dao.inserir(item);
        } else {
            dao.atualizar(item);
        }
    }

    public void excluir(int idVendaProd) { dao.deletar(idVendaProd); }

    public VendaProdutos buscar(int idVendaProd) { return dao.buscarPorId(idVendaProd).orElse(null); }

    public List<VendaProdutos> listar() { return dao.listarTodos(); }

    public List<VendaProdutos> listarPorVenda(int vendaId) { return dao.listarPorVenda(vendaId); }

    public List<VendaProdutos> listarPorProduto(int produtoId) { return dao.listarPorProduto(produtoId); }
}