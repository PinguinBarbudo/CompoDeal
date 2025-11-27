package fahen.com.dao;

import java.util.List;
import java.util.Optional;

import fahen.com.model.Cliente;

public interface ClienteDAO {
	void inserir(Cliente cliente);
    void atualizar(Cliente cliente);
    void deletar(int idCliente);
    Optional<Cliente> buscarPorId(int idCliente);
    List<Cliente> listarTodos();
}//end of interface
