package br.com.fiap.global_solution_2026_2_java.controller;

import br.com.fiap.global_solution_2026_2_java.infra.dao.CategoriaDao;
import br.com.fiap.global_solution_2026_2_java.model.Categoria;
import br.com.fiap.global_solution_2026_2_java.model.CategoriaRepositorio;
import br.com.fiap.global_solution_2026_2_java.service.CategoriaService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;

@RestController
@RequestMapping("/categorias")
public class CategoriaController {

    private final CategoriaService categoriaService;

    public CategoriaController() {
        CategoriaRepositorio categoriaRepositorio = new CategoriaDao();
        categoriaService = new CategoriaService(categoriaRepositorio);
    }

    @GetMapping
    public ResponseEntity<List<Categoria>> listaCategorias() {
        return ResponseEntity.ok(categoriaService.listar());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> buscarCategoria(@PathVariable int id) {
        try{
            return ResponseEntity.ok(categoriaService.buscar(id));
        }catch(NoSuchElementException e){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("erro", e.getMessage()));
        }
    }
}
