package br.com.fiap.global_solution_2026_2_java.model;

import java.util.List;

public interface CategoriaRepositorio {
    List<Categoria> listaCategorias();
    Categoria buscarCategoria(int id);
}
