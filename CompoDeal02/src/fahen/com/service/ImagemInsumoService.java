package fahen.com.service;

import java.util.List;

import fahen.com.dao.ImagemInsumoDAO;
import fahen.com.model.ImagemInsumo;

public class ImagemInsumoService {
    private final ImagemInsumoDAO dao;

    public ImagemInsumoService(ImagemInsumoDAO dao) {
        this.dao = dao;
    }

    public void salvar(ImagemInsumo imagem) {
        if (imagem.getIdImagem() == null) {
            dao.inserir(imagem);
        } else {
            dao.atualizar(imagem);
        }
    }

    public void excluir(int idImagem) { dao.deletar(idImagem); }

    public ImagemInsumo buscar(int idImagem) { return dao.buscarPorId(idImagem).orElse(null); }

    public List<ImagemInsumo> listar() { return dao.listarTodos(); }
}