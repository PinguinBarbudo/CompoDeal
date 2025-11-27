package fahen.com.service;

import java.util.List;

import fahen.com.dao.ImagemProdutoDAO;
import fahen.com.model.ImagemProduto;

public class ImagemProdutoService {
    private final ImagemProdutoDAO dao;

    public ImagemProdutoService(ImagemProdutoDAO dao) {
        this.dao = dao;
    }

    public void salvar(ImagemProduto imagem) {
        if (imagem.getIdImagem() == null) {
            dao.inserir(imagem);
        } else {
            dao.atualizar(imagem);
        }
    }

    public void excluir(int idImagem) { dao.deletar(idImagem); }

    public ImagemProduto buscar(int idImagem) { return dao.buscarPorId(idImagem).orElse(null); }

    public List<ImagemProduto> listar() { return dao.listarTodos(); }
}