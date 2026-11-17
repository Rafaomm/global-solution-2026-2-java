package br.com.fiap.global_solution_2026_2_java.controller;

import br.com.fiap.global_solution_2026_2_java.infra.dao.BairroDao;
import br.com.fiap.global_solution_2026_2_java.model.Bairro;
import br.com.fiap.global_solution_2026_2_java.model.BairroRanking;
import br.com.fiap.global_solution_2026_2_java.model.BairroRepositorio;
import br.com.fiap.global_solution_2026_2_java.service.BairroService;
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
@RequestMapping("/bairros")
public class BairroController {

    private final BairroService bairroService;

    public BairroController() {
        BairroRepositorio bairroRepositorio = new BairroDao();
        bairroService = new BairroService(bairroRepositorio);
    }

    @GetMapping
    public ResponseEntity<List<Bairro>> listaBairros() {
        return ResponseEntity.ok(bairroService.listar());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> buscarBairro(@PathVariable int id) {
        try {
            return ResponseEntity.ok(bairroService.buscar(id));
        } catch (NoSuchElementException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("erro", e.getMessage()));
        }
    }

    @GetMapping("/ranking")
    public ResponseEntity<List<BairroRanking>> ranking() {
        return ResponseEntity.ok(bairroService.ranking());
    }
}
