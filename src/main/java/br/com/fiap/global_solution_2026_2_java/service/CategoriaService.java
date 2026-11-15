package br.com.fiap.global_solution_2026_2_java.service;

import br.com.fiap.global_solution_2026_2_java.model.Categoria;
import br.com.fiap.global_solution_2026_2_java.model.CategoriaRepositorio;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.NoSuchElementException;

public class CategoriaService {

    private final CategoriaRepositorio repositorio;

    public CategoriaService(CategoriaRepositorio repositorio) {
        this.repositorio = repositorio;
    }

    public List<Categoria> listar() {
        return repositorio.listaCategorias();
    }

    public Categoria buscar(int id) {
        Categoria categoria = repositorio.buscarCategoria(id);
        if (categoria == null) {
            throw new NoSuchElementException("Categoria nao encontrada: " + id);
        }
        return categoria;
    }
}
