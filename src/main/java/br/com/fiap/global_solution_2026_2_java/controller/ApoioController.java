package br.com.fiap.global_solution_2026_2_java.controller;

import br.com.fiap.global_solution_2026_2_java.infra.dao.*;
import br.com.fiap.global_solution_2026_2_java.model.Apoio;
import br.com.fiap.global_solution_2026_2_java.model.ApoioRepositorio;
import br.com.fiap.global_solution_2026_2_java.service.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.NoSuchElementException;

@RestController
public class ApoioController {

    private final ApoioService apoioService;

    public ApoioController() {
        ApoioRepositorio apoioRepositorio = new ApoioDao();
        BairroService  bairroService = new BairroService(new BairroDao());
        CidadaoService cidadaoService = new CidadaoService(new CidadaoDao(), bairroService);
        apoioService = new ApoioService(apoioRepositorio,
                new OcorrenciaService(new OcorrenciaDao(), cidadaoService, bairroService,
                        new CategoriaService(new CategoriaDao())),
                cidadaoService);
    }

    @PostMapping("/ocorrencias/{idOcorrencia}/apoios")
    public ResponseEntity<?> registrar(@PathVariable("idOcorrencia") int idOcorrencia,
                                       @RequestParam("idCidadao") int idCidadao){
        try{
            Apoio apoio = apoioService.registrar(idOcorrencia, idCidadao);
            return ResponseEntity.status(HttpStatus.CREATED).body(apoio);
        } catch (IllegalStateException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body(Map.of("erro", e.getMessage()));
        }
    }

    @DeleteMapping("/apoios/{id}")
    public ResponseEntity<?> eliminar(@PathVariable int id){
        try{
            apoioService.remover(id);
            return ResponseEntity.noContent().build();
        }catch(NoSuchElementException e){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("erro", e.getMessage()));
        }
    }
}
