package br.com.fiap.global_solution_2026_2_java.controller;

import br.com.fiap.global_solution_2026_2_java.infra.dao.BairroDao;
import br.com.fiap.global_solution_2026_2_java.infra.dao.CategoriaDao;
import br.com.fiap.global_solution_2026_2_java.infra.dao.UsuarioDao;
import br.com.fiap.global_solution_2026_2_java.infra.dao.OcorrenciaDao;
import br.com.fiap.global_solution_2026_2_java.model.Ocorrencia;
import br.com.fiap.global_solution_2026_2_java.model.OcorrenciaRepositorio;
import br.com.fiap.global_solution_2026_2_java.service.BairroService;
import br.com.fiap.global_solution_2026_2_java.service.CategoriaService;
import br.com.fiap.global_solution_2026_2_java.service.OcorrenciaService;
import br.com.fiap.global_solution_2026_2_java.service.UsuarioService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.NoSuchElementException;

@RestController
@RequestMapping("/ocorrencias")
public class OcorrenciaController {

    private final OcorrenciaService ocorrenciaService;

    public OcorrenciaController(){
        OcorrenciaRepositorio ocorrenciaRepositorio = new OcorrenciaDao();
        ocorrenciaService = new OcorrenciaService(ocorrenciaRepositorio,
                new UsuarioService(new UsuarioDao()),
                new BairroService(new BairroDao()),
                new CategoriaService(new CategoriaDao()));
    }

    @PostMapping
    public ResponseEntity<?> registrar(@RequestBody Ocorrencia ocorrencia) {
        try {
            return ResponseEntity.status(HttpStatus.CREATED).body(ocorrenciaService.registrar(ocorrencia));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(Map.of("erro", e.getMessage()));
        } catch (NoSuchElementException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("erro", e.getMessage()));
        }
    }

    @GetMapping
    public ResponseEntity<?> listaOcorrencias(@RequestParam(name = "status", required = false) String status,
                                              @RequestParam(name = "ordenar", required = false) String ordenar) {
        try {
            return ResponseEntity.ok(ocorrenciaService.listar(status, ordenar));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(Map.of("erro", e.getMessage()));
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> buscarOcorrencia(@PathVariable int id) {
        try {
            return ResponseEntity.ok(ocorrenciaService.buscar(id));
        } catch (NoSuchElementException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("erro", e.getMessage()));
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> atualizar(@PathVariable int id, @RequestBody Ocorrencia oc) {
        try {
            return ResponseEntity.ok(ocorrenciaService.atualizar(id, oc));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(Map.of("erro", e.getMessage()));
        } catch (NoSuchElementException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("erro", e.getMessage()));
        } catch (IllegalStateException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body(Map.of("erro", e.getMessage()));
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> remover(@PathVariable int id, @RequestParam("idUsuario") int idUsuario) {
        try {
            ocorrenciaService.excluir(id, idUsuario);
            return ResponseEntity.noContent().build();
        } catch (NoSuchElementException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("erro", e.getMessage()));
        } catch (IllegalStateException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body(Map.of("erro", e.getMessage()));
        }
    }
}
