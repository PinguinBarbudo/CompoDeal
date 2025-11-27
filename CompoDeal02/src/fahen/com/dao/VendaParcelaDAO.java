package fahen.com.dao;

import java.util.List;
import java.util.Optional;

import fahen.com.model.VendaParcela;

public interface VendaParcelaDAO {
    void inserir(VendaParcela parcela);
    void atualizar(VendaParcela parcela);
    void deletar(int idParcela);
    Optional<VendaParcela> buscarPorId(int idParcela);
    List<VendaParcela> listarTodos();
    List<VendaParcela> listarPorVenda(int vendaId);
}