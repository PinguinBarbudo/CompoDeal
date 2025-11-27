package fahen.com.dao;

import java.util.List;
import java.util.Optional;

import fahen.com.model.CompraProdParcela;

public interface CompraProdParcelaDAO {
    void inserir(CompraProdParcela parcela);
    void atualizar(CompraProdParcela parcela);
    void deletar(int idParcela);
    Optional<CompraProdParcela> buscarPorId(int idParcela);
    List<CompraProdParcela> listarTodos();
    List<CompraProdParcela> listarPorCompra(int compraProdId);
}