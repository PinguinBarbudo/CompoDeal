package fahen.com.service;

import java.util.List;

import fahen.com.dao.CompraInsDAO;
import fahen.com.model.CompraIns;

public class CompraInsService {
    private final CompraInsDAO dao;

    public CompraInsService(CompraInsDAO dao) {
        this.dao = dao;
    }

    public void salvar(CompraIns compra) {
        if (compra.getIdCompra() == null) {
            dao.inserir(compra);
        } else {
            dao.atualizar(compra);
        }
    }

    public void excluir(int idCompra) { dao.deletar(idCompra); }

    public CompraIns buscar(int idCompra) { return dao.buscarPorId(idCompra).orElse(null); }

    public List<CompraIns> listar() { return dao.listarTodos(); }

    public List<CompraIns> listarPorFornecedor(int fornecedorId) { return dao.listarPorFornecedor(fornecedorId); }
}