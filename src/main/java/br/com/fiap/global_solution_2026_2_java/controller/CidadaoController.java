package br.com.fiap.global_solution_2026_2_java.controller;

import br.com.fiap.global_solution_2026_2_java.infra.dao.BairroDao;
import br.com.fiap.global_solution_2026_2_java.infra.dao.CidadaoDao;
import br.com.fiap.global_solution_2026_2_java.model.Cidadao;
import br.com.fiap.global_solution_2026_2_java.model.CidadaoRepositorio;
import br.com.fiap.global_solution_2026_2_java.service.BairroService;
import br.com.fiap.global_solution_2026_2_java.service.CidadaoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.NoSuchElementException;

@RestController
@RequestMapping("/cidadao")
public class CidadaoController {

    private final CidadaoService cidadaoService;

    public CidadaoController() {
        CidadaoRepositorio cidadaoRepositorio = new CidadaoDao();
        cidadaoService = new CidadaoService(cidadaoRepositorio,
                new BairroService(new BairroDao()));
    }

    @PostMapping("/cadastro")
    public ResponseEntity<?> cadastro(@RequestBody Cidadao cidadao) {
        try{
            cidadaoService.cadastroCidadao(cidadao);
            return ResponseEntity.status(HttpStatus.CREATED).body(Map.of
                    ("nomeCidadao", cidadao.getNomeCidadao(), "email", cidadao.getEmailCidadao()));
        }catch(IllegalArgumentException e){
            return ResponseEntity.badRequest().body(Map.of("erro", e.getMessage()));
        }catch (NoSuchElementException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("erro", e.getMessage()));
        } catch (IllegalStateException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body(Map.of("erro", e.getMessage()));
        }
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Cidadao cidadao) {
        try{
            Cidadao logado =cidadaoService.loginAutenticacao(cidadao.getEmailCidadao(), cidadao.getSenha());
            return ResponseEntity.ok(Map.of(
                    "id", logado.getIdCidadao(),
                    "nome", logado.getNomeCidadao(),
                    "email", logado.getEmailCidadao()
                ));
        }catch(IllegalArgumentException e){
            return ResponseEntity.badRequest().body(Map.of("erro", e.getMessage()));
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> buscar(@PathVariable int id) {
        try{
            Cidadao c = cidadaoService.buscarPorId(id);
            return ResponseEntity.ok(Map.of(
                    "id", c.getIdCidadao(),
                    "nome", c.getNomeCidadao(),
                    "email", c.getEmailCidadao(),
                    "bairro", c.getBairro()
                    ));
        }catch(NoSuchElementException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("erro", e.getMessage()));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(Map.of("erro", e.getMessage()));
        }
    }
}
