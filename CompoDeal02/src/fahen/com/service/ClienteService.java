package fahen.com.service;

import java.util.List;

import fahen.com.dao.ClienteDAO;
import fahen.com.model.Cliente;

public class ClienteService {
    private final ClienteDAO dao;

    public ClienteService(ClienteDAO dao) {
        this.dao = dao;
    }

    public void salvar(Cliente cliente) {
        if (cliente.getIdCliente() == null) {
            dao.inserir(cliente);
        } else {
            dao.atualizar(cliente);
        }
    }

    public void excluir(int idCliente) { dao.deletar(idCliente); }

    public Cliente buscar(int idCliente) { return dao.buscarPorId(idCliente).orElse(null); }

    public List<Cliente> listar() { return dao.listarTodos(); }
}//end of class