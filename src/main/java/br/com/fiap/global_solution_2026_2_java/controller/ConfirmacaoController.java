package br.com.fiap.global_solution_2026_2_java.controller;

import br.com.fiap.global_solution_2026_2_java.infra.dao.*;
import br.com.fiap.global_solution_2026_2_java.model.Confirmacao;
import br.com.fiap.global_solution_2026_2_java.service.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.NoSuchElementException;

@RestController
@RequestMapping("/ocorrencias/{idOcorrencia}/confirmacoes")
public class ConfirmacaoController {

    private final ConfirmacaoService confirmacaoService;

    public ConfirmacaoController() {
        UsuarioService usuarioService = new UsuarioService(new UsuarioDao());
        OcorrenciaService ocorrenciaService = new OcorrenciaService(new OcorrenciaDao(),
                usuarioService,
                new BairroService(new BairroDao()),
                new CategoriaService(new CategoriaDao()));
        confirmacaoService = new ConfirmacaoService(new ConfirmacaoDao(), ocorrenciaService, usuarioService);
    }

    @PostMapping
    public ResponseEntity<?> registrar(@PathVariable("idOcorrencia") int idOcorrencia,
                                       @RequestParam("idUsuario") int idUsuario) {
        try {
            Confirmacao confirmacao = confirmacaoService.registrar(idOcorrencia, idUsuario);
            return ResponseEntity.status(HttpStatus.CREATED).body(confirmacao);
        } catch (NoSuchElementException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("erro", e.getMessage()));
        } catch (IllegalStateException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body(Map.of("erro", e.getMessage()));
        }
    }

    @DeleteMapping
    public ResponseEntity<?> eliminar(@PathVariable("idOcorrencia") int idOcorrencia,
                                      @RequestParam("idUsuario") int idUsuario) {
        try {
            confirmacaoService.remover(idOcorrencia, idUsuario);
            return ResponseEntity.noContent().build();
        } catch (NoSuchElementException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("erro", e.getMessage()));
        }
    }
}
