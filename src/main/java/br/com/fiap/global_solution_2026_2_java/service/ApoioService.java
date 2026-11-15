package br.com.fiap.global_solution_2026_2_java.service;

import br.com.fiap.global_solution_2026_2_java.model.Apoio;
import br.com.fiap.global_solution_2026_2_java.model.ApoioRepositorio;
import br.com.fiap.global_solution_2026_2_java.model.Ocorrencia;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.util.NoSuchElementException;

public class ApoioService {

    private final ApoioRepositorio repositorio;
    private final OcorrenciaService ocorrenciaService;
    private final CidadaoService cidadaoService;

    public ApoioService(ApoioRepositorio repositorio,
                        OcorrenciaService ocorrenciaService,
                        CidadaoService cidadaoService) {
        this.repositorio = repositorio;
        this.ocorrenciaService = ocorrenciaService;
        this.cidadaoService = cidadaoService;
    }

    public Apoio registrar(int idOcorrencia, int idCidadao) {
        Ocorrencia ocorrencia = ocorrenciaService.buscar(idOcorrencia);
        cidadaoService.buscarPorId(idCidadao);

        if (ocorrencia.getIdCidadao() == idCidadao) {
            throw new IllegalStateException("Voce nao pode apoiar a propria ocorrencia");
        }
        if (OcorrenciaService.RESOLVIDA.equals(ocorrencia.getStatus())) {
            throw new IllegalStateException("Ocorrencia ja resolvida nao recebe novos apoios");
        }
        if (repositorio.existe(idOcorrencia, idCidadao)) {
            throw new IllegalStateException("Voce ja apoiou esta ocorrencia");
        }

        Apoio apoio = new Apoio();
        apoio.setIdOcorrencia(idOcorrencia);
        apoio.setIdCidadao(idCidadao);
        repositorio.registrar(apoio);
        return repositorio.buscarApoio(apoio.getIdApoio());
    }

    public void remover(int idApoio) {
        if (repositorio.buscarApoio(idApoio) == null) {
            throw new NoSuchElementException("Apoio nao encontrado: " + idApoio);
        }
        repositorio.remover(idApoio);
    }
}
