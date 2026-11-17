package br.com.fiap.global_solution_2026_2_java.controller;

import br.com.fiap.global_solution_2026_2_java.infra.dao.*;
import br.com.fiap.global_solution_2026_2_java.model.HistoricoStatus;
import br.com.fiap.global_solution_2026_2_java.service.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.NoSuchElementException;

@RestController
@RequestMapping("/ocorrencias/{idOcorrencia}/historico")
public class HistoricoStatusController {

    private final HistoricoStatusService historicoService;

    public HistoricoStatusController() {
        UsuarioService usuarioService = new UsuarioService(new UsuarioDao());
        OcorrenciaService ocorrenciaService = new OcorrenciaService(new OcorrenciaDao(),
                usuarioService,
                new BairroService(new BairroDao()),
                new CategoriaService(new CategoriaDao()));
        historicoService = new HistoricoStatusService(new HistoricoStatusDao(), ocorrenciaService, usuarioService);
    }

    @PostMapping
    public ResponseEntity<?> registrar(@PathVariable int idOcorrencia,
                                       @RequestBody HistoricoStatus historico) {
        try {
            HistoricoStatus criado = historicoService.registrar(idOcorrencia, historico);
            return ResponseEntity.status(HttpStatus.CREATED).body(criado);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(Map.of("erro", e.getMessage()));
        } catch (SecurityException e) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body(Map.of("erro", e.getMessage()));
        } catch (NoSuchElementException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("erro", e.getMessage()));
        } catch (IllegalStateException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body(Map.of("erro", e.getMessage()));
        }
    }

    @GetMapping
    public ResponseEntity<?> listar(@PathVariable int idOcorrencia) {
        try {
            return ResponseEntity.ok(historicoService.listarPorOcorrencia(idOcorrencia));
        } catch (NoSuchElementException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("erro", e.getMessage()));
        }
    }
}
