package fahen.com.service;

import java.util.List;

import fahen.com.dao.FornecedorDAO;
import fahen.com.model.Fornecedor;

public class FornecedorService {
    private final FornecedorDAO dao;

    public FornecedorService(FornecedorDAO dao) {
        this.dao = dao;
    }

    public void salvar(Fornecedor fornecedor) {
        if (fornecedor.getId() == null) {
            dao.inserir(fornecedor);
        } else {
            dao.atualizar(fornecedor);
        }
    }

    public void excluir(int id) { dao.deletar(id); }

    public Fornecedor buscar(int id) { return dao.buscarPorId(id).orElse(null); }

    public List<Fornecedor> listar() { return dao.listarTodos(); }
}