package fahen.com.dao;

import java.util.List;
import java.util.Optional;

import fahen.com.model.CompraInsumo;

public interface CompraInsumoDAO {
    void inserir(CompraInsumo item);
    void atualizar(CompraInsumo item);
    void deletar(int idCompraInsumo);
    Optional<CompraInsumo> buscarPorId(int idCompraInsumo);
    List<CompraInsumo> listarTodos();
    List<CompraInsumo> listarPorCompra(int compraId);
    List<CompraInsumo> listarPorInsumo(int insumoId);
}