package fahen.com.dao;

import java.util.List;
import java.util.Optional;

import fahen.com.model.CompraIns;

public interface CompraInsDAO {
    void inserir(CompraIns compra);
    void atualizar(CompraIns compra);
    void deletar(int idCompra);
    Optional<CompraIns> buscarPorId(int idCompra);
    List<CompraIns> listarTodos();
    List<CompraIns> listarPorFornecedor(int fornecedorId);
}