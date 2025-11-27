package fahen.com.dao;

import java.util.List;
import java.util.Optional;

import fahen.com.model.ImagemProduto;

public interface ImagemProdutoDAO {
    void inserir(ImagemProduto imagem);
    void atualizar(ImagemProduto imagem);
    void deletar(int idImagem);
    Optional<ImagemProduto> buscarPorId(int idImagem);
    List<ImagemProduto> listarTodos();
}