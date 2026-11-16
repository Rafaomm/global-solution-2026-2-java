package br.com.fiap.global_solution_2026_2_java.controller;

import br.com.fiap.global_solution_2026_2_java.infra.dao.*;
import br.com.fiap.global_solution_2026_2_java.model.AtualizacaoStatus;
import br.com.fiap.global_solution_2026_2_java.model.AtualizacaoStatusRepositorio;
import br.com.fiap.global_solution_2026_2_java.service.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;

@RestController
@RequestMapping("/ocorrencias/{idOcorrencia}/atualizacoes")
public class AtualizacaoStatusController {

    private final AtualizacaoStatusService atualizacaoStatusService;

    public AtualizacaoStatusController(){
        AtualizacaoStatusRepositorio atualizaRepositorio = new AtualizacaoStatusDao();
        BairroService bairroService = new BairroService(new BairroDao());
        CidadaoService cidadaoService = new CidadaoService(new CidadaoDao(), bairroService);
        atualizacaoStatusService = new AtualizacaoStatusService(atualizaRepositorio,
                new OcorrenciaService(new OcorrenciaDao(), cidadaoService, bairroService,
                        new CategoriaService(new CategoriaDao())));
    }

    @PostMapping
    public ResponseEntity<?> registrar(@PathVariable int idOcorrencia,
                                       @RequestBody AtualizacaoStatus atualizacao){
        try {
            AtualizacaoStatus criada = atualizacaoStatusService.registrar(idOcorrencia, atualizacao);
            return ResponseEntity.status(HttpStatus.CREATED).body(criada);
        }catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(Map.of("erro", e.getMessage()));
        }
    }

    @GetMapping
    public ResponseEntity<?> listar(@PathVariable int idOcorrencia) {
        try{
            return ResponseEntity.ok(atualizacaoStatusService.listarPorOcorrencia(idOcorrencia));
        }catch(NoSuchElementException e){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("erro", e.getMessage()));
        }
    }
}
