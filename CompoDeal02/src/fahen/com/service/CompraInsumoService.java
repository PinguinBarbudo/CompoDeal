package fahen.com.service;

import java.util.List;

import fahen.com.dao.CompraInsumoDAO;
import fahen.com.model.CompraInsumo;

public class CompraInsumoService {
    private final CompraInsumoDAO dao;

    public CompraInsumoService(CompraInsumoDAO dao) {
        this.dao = dao;
    }

    // Salvar (inserir ou atualizar)
    public void salvar(CompraInsumo item) {
        if (item.getIdCompraInsumo() == null) {
            dao.inserir(item);
        } else {
            dao.atualizar(item);
        }
    }

    // Excluir
    public void excluir(int idCompraInsumo) {
        dao.deletar(idCompraInsumo);
    }

    // Buscar por ID
    public CompraInsumo buscar(int idCompraInsumo) {
        return dao.buscarPorId(idCompraInsumo).orElse(null);
    }

    // Listar todos
    public List<CompraInsumo> listar() {
        return dao.listarTodos();
    }

    // Listar por compra
    public List<CompraInsumo> listarPorCompra(int compraId) {
        return dao.listarPorCompra(compraId);
    }

    // Listar por insumo
    public List<CompraInsumo> listarPorInsumo(int insumoId) {
        return dao.listarPorInsumo(insumoId);
    }
}