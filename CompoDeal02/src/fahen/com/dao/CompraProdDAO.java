package fahen.com.dao;

import java.util.List;
import java.util.Optional;

import fahen.com.model.CompraProd;

public interface CompraProdDAO {
    void inserir(CompraProd compra);
    void atualizar(CompraProd compra);
    void deletar(int idCompraProd);
    Optional<CompraProd> buscarPorId(int idCompraProd);
    List<CompraProd> listarTodos();
    List<CompraProd> listarPorFornecedor(int fornecedorId);
}