package fahen.com.dao;

import java.util.List;
import java.util.Optional;

import fahen.com.model.CompraInsParcela;

public interface CompraInsParcelaDAO {
    void inserir(CompraInsParcela parcela);
    void atualizar(CompraInsParcela parcela);
    void deletar(int idParcela);
    Optional<CompraInsParcela> buscarPorId(int idParcela);
    List<CompraInsParcela> listarTodos();
    List<CompraInsParcela> listarPorCompra(int compraInsId);
}