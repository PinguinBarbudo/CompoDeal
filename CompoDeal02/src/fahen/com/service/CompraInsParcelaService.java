package fahen.com.service;

import java.util.List;

import fahen.com.dao.CompraInsParcelaDAO;
import fahen.com.model.CompraInsParcela;

public class CompraInsParcelaService {
    private final CompraInsParcelaDAO dao;

    public CompraInsParcelaService(CompraInsParcelaDAO dao) {
        this.dao = dao;
    }

    public void salvar(CompraInsParcela parcela) {
        if (parcela.getIdParcela() == null) {
            dao.inserir(parcela);
        } else {
            dao.atualizar(parcela);
        }
    }

    public void excluir(int idParcela) { dao.deletar(idParcela); }

    public CompraInsParcela buscar(int idParcela) { return dao.buscarPorId(idParcela).orElse(null); }

    public List<CompraInsParcela> listar() { return dao.listarTodos(); }

    public List<CompraInsParcela> listarPorCompra(int compraInsId) { return dao.listarPorCompra(compraInsId); }
}