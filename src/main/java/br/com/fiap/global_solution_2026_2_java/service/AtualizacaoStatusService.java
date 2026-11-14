package br.com.fiap.global_solution_2026_2_java.service;

import br.com.fiap.global_solution_2026_2_java.model.AtualizacaoStatus;
import br.com.fiap.global_solution_2026_2_java.model.AtualizacaoStatusRepositorio;
import br.com.fiap.global_solution_2026_2_java.model.Ocorrencia;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

public class AtualizacaoStatusService {

    private static final List<String> FLUXO =
            List.of("ABERTA", "EM_ANALISE", "EM_ANDAMENTO", "RESOLVIDA");

    private final AtualizacaoStatusRepositorio repositorio;
    private final OcorrenciaService ocorrenciaService;

    public AtualizacaoStatusService(AtualizacaoStatusRepositorio repositorio,
                                    OcorrenciaService ocorrenciaService) {
        this.repositorio = repositorio;
        this.ocorrenciaService = ocorrenciaService;
    }

    public AtualizacaoStatus registrar(int idOcorrencia, AtualizacaoStatus atualizacao) {
        Ocorrencia ocorrencia = ocorrenciaService.buscar(idOcorrencia);

        if (atualizacao == null || atualizacao.getStatusNovo() == null || atualizacao.getStatusNovo().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Informe o novo status");
        }
        String novo = atualizacao.getStatusNovo().trim().toUpperCase();
        if (!FLUXO.contains(novo)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Status invalido: " + atualizacao.getStatusNovo());
        }
        if (atualizacao.getAtualizacao() != null && atualizacao.getAtualizacao().length() > 300) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "A atualizacao deve ter no maximo 300 caracteres");
        }

        int posAtual = FLUXO.indexOf(ocorrencia.getStatus());
        int posNovo = FLUXO.indexOf(novo);
        if (posNovo != posAtual + 1) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "Transicao invalida: " + ocorrencia.getStatus() + " -> " + novo);
        }

        atualizacao.setIdOcorrencia(idOcorrencia);
        atualizacao.setStatusNovo(novo);
        repositorio.registrar(atualizacao);
        return repositorio.buscarAtualizacaoStatus(atualizacao.getIdAtualizacao());
    }

    public List<AtualizacaoStatus> listarPorOcorrencia(int idOcorrencia) {
        ocorrenciaService.buscar(idOcorrencia);
        return repositorio.listarPorOcorrencia(idOcorrencia);
    }
}
