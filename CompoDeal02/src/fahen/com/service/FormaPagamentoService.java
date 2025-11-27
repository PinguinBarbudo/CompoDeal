package fahen.com.service;

import java.util.List;

import fahen.com.dao.FormaPagamentoDAO;
import fahen.com.model.FormaPagamento;

public class FormaPagamentoService {
    private final FormaPagamentoDAO dao;

    public FormaPagamentoService(FormaPagamentoDAO dao) {
        this.dao = dao;
    }

    public void salvar(FormaPagamento formaPagamento) {
        if (formaPagamento.getIdForma() == null) {
            dao.inserir(formaPagamento);
        } else {
            dao.atualizar(formaPagamento);
        }
    }

    public void excluir(int idForma) { dao.deletar(idForma); }

    public FormaPagamento buscar(int idForma) { return dao.buscarPorId(idForma).orElse(null); }

    public List<FormaPagamento> listar() { return dao.listarTodos(); }
}