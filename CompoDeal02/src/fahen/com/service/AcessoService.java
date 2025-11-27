package fahen.com.service;

import java.util.List;

import fahen.com.dao.AcessoDAO;
import fahen.com.model.Acesso;

public class AcessoService {
    private final AcessoDAO dao;

    public AcessoService(AcessoDAO dao) {
        this.dao = dao;
    }

    public void salvar(Acesso acesso) {
        if (acesso.getIdAcesso() == null) {
            dao.inserir(acesso);
        } else {
            dao.atualizar(acesso);
        }
    }

    public void excluir(int idAcesso) { dao.deletar(idAcesso); }

    public Acesso buscar(int idAcesso) { return dao.buscarPorId(idAcesso).orElse(null); }

    public Acesso buscarPorLogin(String login) { return dao.buscarPorLogin(login).orElse(null); }

    public List<Acesso> listar() { return dao.listarTodos(); }
}