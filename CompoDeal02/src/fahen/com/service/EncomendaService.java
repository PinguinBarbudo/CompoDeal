package fahen.com.service;

import java.util.List;

import fahen.com.dao.EncomendaDAO;
import fahen.com.model.Encomenda;

public class EncomendaService {
    private final EncomendaDAO dao;

    public EncomendaService(EncomendaDAO dao) {
        this.dao = dao;
    }

    public void salvar(Encomenda encomenda) {
        if (encomenda.getIdEncomenda() == null) {
            dao.inserir(encomenda);
        } else {
            dao.atualizar(encomenda);
        }
    }

    public void excluir(int idEncomenda) { dao.deletar(idEncomenda); }

    public Encomenda buscar(int idEncomenda) { return dao.buscarPorId(idEncomenda).orElse(null); }

    public List<Encomenda> listar() { return dao.listarTodos(); }

    public List<Encomenda> listarPorCliente(int clienteId) { return dao.listarPorCliente(clienteId); }
}