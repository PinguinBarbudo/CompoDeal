package fahen.com.service;

import java.util.List;

import fahen.com.dao.CompraProdDAO;
import fahen.com.model.CompraProd;

public class CompraProdService {
    private final CompraProdDAO dao;

    public CompraProdService(CompraProdDAO dao) {
        this.dao = dao;
    }

    public void salvar(CompraProd compra) {
        if (compra.getIdCompraProd() == null) {
            dao.inserir(compra);
        } else {
            dao.atualizar(compra);
        }
    }

    public void excluir(int idCompraProd) { dao.deletar(idCompraProd); }

    public CompraProd buscar(int idCompraProd) { return dao.buscarPorId(idCompraProd).orElse(null); }

    public List<CompraProd> listar() { return dao.listarTodos(); }

    public List<CompraProd> listarPorFornecedor(int fornecedorId) { return dao.listarPorFornecedor(fornecedorId); }
}