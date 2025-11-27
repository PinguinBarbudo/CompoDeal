package fahen.com.service;

import java.util.List;

import fahen.com.dao.VendaDAO;
import fahen.com.model.Venda;

public class VendaService {
    private final VendaDAO dao;

    public VendaService(VendaDAO dao) {
        this.dao = dao;
    }

    public void salvar(Venda venda) {
        if (venda.getIdVenda() == null) {
            dao.inserir(venda);
        } else {
            dao.atualizar(venda);
        }
    }

    public void excluir(int idVenda) { dao.deletar(idVenda); }

    public Venda buscar(int idVenda) { return dao.buscarPorId(idVenda).orElse(null); }

    public List<Venda> listar() { return dao.listarTodos(); }

    public List<Venda> listarPorCliente(int clienteId) { return dao.listarPorCliente(clienteId); }
}