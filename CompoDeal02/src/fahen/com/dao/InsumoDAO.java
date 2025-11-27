package fahen.com.dao;

import java.util.List;
import java.util.Optional;

import fahen.com.model.Insumo;

public interface InsumoDAO {
    void inserir(Insumo insumo);
    void atualizar(Insumo insumo);
    void deletar(int idInsumo);
    Optional<Insumo> buscarPorId(int idInsumo);
    List<Insumo> listarTodos();
}