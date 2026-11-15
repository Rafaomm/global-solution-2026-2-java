package br.com.fiap.global_solution_2026_2_java.controller;

import br.com.fiap.global_solution_2026_2_java.infra.dao.BairroDao;
import br.com.fiap.global_solution_2026_2_java.infra.dao.CategoriaDao;
import br.com.fiap.global_solution_2026_2_java.infra.dao.CidadaoDao;
import br.com.fiap.global_solution_2026_2_java.infra.dao.OcorrenciaDao;
import br.com.fiap.global_solution_2026_2_java.model.Ocorrencia;
import br.com.fiap.global_solution_2026_2_java.model.OcorrenciaRepositorio;
import br.com.fiap.global_solution_2026_2_java.service.BairroService;
import br.com.fiap.global_solution_2026_2_java.service.CategoriaService;
import br.com.fiap.global_solution_2026_2_java.service.CidadaoService;
import br.com.fiap.global_solution_2026_2_java.service.OcorrenciaService;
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
        BairroService bairroService = new BairroService(new BairroDao());
        ocorrenciaService = new OcorrenciaService(ocorrenciaRepositorio,
                new CidadaoService(new CidadaoDao(), bairroService),
                bairroService, new CategoriaService(new CategoriaDao()));
    }

    @PostMapping
    public ResponseEntity<?> registrar(@RequestBody Ocorrencia ocorrencia){
        try{
            return ResponseEntity.status(HttpStatus.CREATED).body(ocorrenciaService.registrar(ocorrencia));
        }catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(Map.of("erro", e.getMessage()));
        }
    }

    @GetMapping
    public ResponseEntity<?> listaOcorrencias(@RequestParam(name = "status", required = false) String status) {
        try{
            return ResponseEntity.ok(ocorrenciaService.listar(status));
        }catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(Map.of("erro", e.getMessage()));
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> buscarOcorrencia(@PathVariable int id) {
        try{
            return  ResponseEntity.ok(ocorrenciaService.buscar(id));
        }catch(NoSuchElementException e){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("erro", e.getMessage()));
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> atualizar(@PathVariable int id, @RequestBody Ocorrencia oc){
        try{
            return ResponseEntity.ok(ocorrenciaService.atualizar(id,oc));
        }catch(IllegalStateException e){
            return ResponseEntity.status(HttpStatus.CONFLICT).body(Map.of("erro", e.getMessage()));
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> remover(@PathVariable int id, @RequestParam("idCidadao") int idCidadao){
        try{
            ocorrenciaService.excluir(id,idCidadao);
            return ResponseEntity.noContent().build();
        }catch(IllegalStateException e){
            return ResponseEntity.status(HttpStatus.CONFLICT).body(Map.of("erro", e.getMessage()));
        }
    }
}
