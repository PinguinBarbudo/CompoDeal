package fahen.com.dao;

import java.util.List;
import java.util.Optional;

import fahen.com.model.ImagemInsumo;

public interface ImagemInsumoDAO {
    void inserir(ImagemInsumo imagem);
    void atualizar(ImagemInsumo imagem);
    void deletar(int idImagem);
    Optional<ImagemInsumo> buscarPorId(int idImagem);
    List<ImagemInsumo> listarTodos();
}