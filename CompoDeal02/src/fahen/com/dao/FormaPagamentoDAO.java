package fahen.com.dao;

import java.util.List;
import java.util.Optional;

import fahen.com.model.FormaPagamento;

public interface FormaPagamentoDAO {
    void inserir(FormaPagamento formaPagamento);
    void atualizar(FormaPagamento formaPagamento);
    void deletar(int idForma);
    Optional<FormaPagamento> buscarPorId(int idForma);
    List<FormaPagamento> listarTodos();
}