package fahen.com.service;

import java.util.List;

import fahen.com.dao.InsumoDAO;
import fahen.com.model.Insumo;

public class InsumoService {
    private final InsumoDAO dao;

    public InsumoService(InsumoDAO dao) {
        this.dao = dao;
    }

    public void salvar(Insumo insumo) {
        if (insumo.getIdInsumo() == null) {
            dao.inserir(insumo);
        } else {
            dao.atualizar(insumo);
        }
    }

    public void excluir(int idInsumo) { dao.deletar(idInsumo); }

    public Insumo buscar(int idInsumo) { return dao.buscarPorId(idInsumo).orElse(null); }

    public List<Insumo> listar() { return dao.listarTodos(); }
}