package br.com.fiap.global_solution_2026_2_java.service;

import br.com.fiap.global_solution_2026_2_java.model.Confirmacao;
import br.com.fiap.global_solution_2026_2_java.model.ConfirmacaoRepositorio;
import br.com.fiap.global_solution_2026_2_java.model.Ocorrencia;

import java.util.NoSuchElementException;

public class ConfirmacaoService {

    private final ConfirmacaoRepositorio repositorio;
    private final OcorrenciaService ocorrenciaService;
    private final UsuarioService usuarioService;

    public ConfirmacaoService(ConfirmacaoRepositorio repositorio,
                              OcorrenciaService ocorrenciaService,
                              UsuarioService usuarioService) {
        this.repositorio = repositorio;
        this.ocorrenciaService = ocorrenciaService;
        this.usuarioService = usuarioService;
    }

    public Confirmacao registrar(int idOcorrencia, int idUsuario) {
        Ocorrencia ocorrencia = ocorrenciaService.buscar(idOcorrencia);
        usuarioService.buscarPorId(idUsuario);

        if (ocorrencia.getIdUsuario() == idUsuario) {
            throw new IllegalStateException("Voce nao pode confirmar a propria ocorrencia");
        }
        if (OcorrenciaService.RESOLVIDA.equals(ocorrencia.getStatus())
                || OcorrenciaService.CANCELADA.equals(ocorrencia.getStatus())) {
            throw new IllegalStateException("Ocorrencia encerrada nao recebe novas confirmacoes");
        }
        if (repositorio.existe(idUsuario, idOcorrencia)) {
            throw new IllegalStateException("Voce ja confirmou esta ocorrencia");
        }

        Confirmacao confirmacao = new Confirmacao();
        confirmacao.setIdUsuario(idUsuario);
        confirmacao.setIdOcorrencia(idOcorrencia);
        repositorio.registrar(confirmacao);
        return confirmacao;
    }

    public void remover(int idOcorrencia, int idUsuario) {
        if (!repositorio.existe(idUsuario, idOcorrencia)) {
            throw new NoSuchElementException("Confirmacao nao encontrada");
        }
        repositorio.remover(idUsuario, idOcorrencia);
    }
}
