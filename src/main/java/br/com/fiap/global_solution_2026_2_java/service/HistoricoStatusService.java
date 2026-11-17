package br.com.fiap.global_solution_2026_2_java.service;

import br.com.fiap.global_solution_2026_2_java.model.HistoricoStatus;
import br.com.fiap.global_solution_2026_2_java.model.HistoricoStatusRepositorio;
import br.com.fiap.global_solution_2026_2_java.model.Ocorrencia;
import br.com.fiap.global_solution_2026_2_java.model.Usuario;

import java.util.List;
import java.util.Map;

public class HistoricoStatusService {

    private static final Map<String, List<String>> TRANSICOES = Map.of(
            OcorrenciaService.ABERTA, List.of(OcorrenciaService.EM_ANALISE, OcorrenciaService.CANCELADA),
            OcorrenciaService.EM_ANALISE, List.of(OcorrenciaService.EM_ATENDIMENTO, OcorrenciaService.CANCELADA),
            OcorrenciaService.EM_ATENDIMENTO, List.of(OcorrenciaService.RESOLVIDA, OcorrenciaService.CANCELADA)
    );

    private final HistoricoStatusRepositorio repositorio;
    private final OcorrenciaService ocorrenciaService;
    private final UsuarioService usuarioService;

    public HistoricoStatusService(HistoricoStatusRepositorio repositorio,
                                  OcorrenciaService ocorrenciaService,
                                  UsuarioService usuarioService) {
        this.repositorio = repositorio;
        this.ocorrenciaService = ocorrenciaService;
        this.usuarioService = usuarioService;
    }

    public HistoricoStatus registrar(int idOcorrencia, HistoricoStatus h) {
        Ocorrencia ocorrencia = ocorrenciaService.buscar(idOcorrencia);

        if (h == null || h.getStatusNovo() == null || h.getStatusNovo().isBlank()) {
            throw new IllegalArgumentException("Informe o novo status");
        }
        String novo = h.getStatusNovo().trim().toUpperCase();
        if (!OcorrenciaService.STATUS_VALIDOS.contains(novo)) {
            throw new IllegalArgumentException("Status invalido: " + h.getStatusNovo());
        }
        if (h.getObservacao() == null || h.getObservacao().isBlank() || h.getObservacao().length() > 250) {
            throw new IllegalArgumentException("Observacao obrigatoria (ate 250 caracteres)");
        }

        Usuario usuario = usuarioService.buscarPorId(h.getIdUsuario());
        boolean prefeitura = Usuario.PREFEITURA.equals(usuario.getPerfil());
        boolean autorCancelando = usuario.getIdUsuario() == ocorrencia.getIdUsuario()
                && OcorrenciaService.ABERTA.equals(ocorrencia.getStatus())
                && OcorrenciaService.CANCELADA.equals(novo);
        if (!prefeitura && !autorCancelando) {
            throw new SecurityException("Voce nao tem permissao para alterar o status");
        }

        List<String> permitidas = TRANSICOES.getOrDefault(ocorrencia.getStatus(), List.of());
        if (!permitidas.contains(novo)) {
            throw new IllegalStateException("Transicao invalida: " + ocorrencia.getStatus() + " -> " + novo);
        }

        h.setIdOcorrencia(idOcorrencia);
        h.setStatusNovo(novo);
        repositorio.registrar(h);
        return repositorio.buscarHistorico(h.getIdHistorico());
    }

    public List<HistoricoStatus> listarPorOcorrencia(int idOcorrencia) {
        ocorrenciaService.buscar(idOcorrencia);
        return repositorio.listarPorOcorrencia(idOcorrencia);
    }
}
