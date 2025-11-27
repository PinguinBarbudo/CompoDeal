package fahen.com.dao;

import java.util.List;
import java.util.Optional;

import fahen.com.model.Encomenda;

public interface EncomendaDAO {
    void inserir(Encomenda encomenda);
    void atualizar(Encomenda encomenda);
    void deletar(int idEncomenda);
    Optional<Encomenda> buscarPorId(int idEncomenda);
    List<Encomenda> listarTodos();
    List<Encomenda> listarPorCliente(int clienteId);
}