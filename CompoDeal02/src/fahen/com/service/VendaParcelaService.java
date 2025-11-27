package fahen.com.service;

import java.util.List;

import fahen.com.dao.VendaParcelaDAO;
import fahen.com.model.VendaParcela;

public class VendaParcelaService {
    private final VendaParcelaDAO dao;

    public VendaParcelaService(VendaParcelaDAO dao) {
        this.dao = dao;
    }

    public void salvar(VendaParcela parcela) {
        if (parcela.getIdParcela() == null) {
            dao.inserir(parcela);
        } else {
            dao.atualizar(parcela);
        }
    }

    public void excluir(int idParcela) { dao.deletar(idParcela); }

    public VendaParcela buscar(int idParcela) { return dao.buscarPorId(idParcela).orElse(null); }

    public List<VendaParcela> listar() { return dao.listarTodos(); }

    public List<VendaParcela> listarPorVenda(int vendaId) { return dao.listarPorVenda(vendaId); }
}