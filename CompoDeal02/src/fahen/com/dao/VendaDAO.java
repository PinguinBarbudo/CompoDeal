package fahen.com.dao;

import java.util.List;
import java.util.Optional;

import fahen.com.model.Venda;

public interface VendaDAO {
    void inserir(Venda venda);
    void atualizar(Venda venda);
    void deletar(int idVenda);
    Optional<Venda> buscarPorId(int idVenda);
    List<Venda> listarTodos();
    List<Venda> listarPorCliente(int clienteId);
}