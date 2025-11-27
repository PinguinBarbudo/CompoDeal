package fahen.com.service;

import java.util.List;

import fahen.com.dao.CompraProdParcelaDAO;
import fahen.com.model.CompraProdParcela;

public class CompraProdParcelaService {
    private final CompraProdParcelaDAO dao;

    public CompraProdParcelaService(CompraProdParcelaDAO dao) {
        this.dao = dao;
    }

    public void salvar(CompraProdParcela parcela) {
        if (parcela.getIdParcela() == null) {
            dao.inserir(parcela);
        } else {
            dao.atualizar(parcela);
        }
    }

    public void excluir(int idParcela) { dao.deletar(idParcela); }

    public CompraProdParcela buscar(int idParcela) { return dao.buscarPorId(idParcela).orElse(null); }

    public List<CompraProdParcela> listar() { return dao.listarTodos(); }

    public List<CompraProdParcela> listarPorCompra(int compraProdId) { return dao.listarPorCompra(compraProdId); }
}