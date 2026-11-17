package br.com.fiap.global_solution_2026_2_java.service;

import br.com.fiap.global_solution_2026_2_java.model.Ocorrencia;
import br.com.fiap.global_solution_2026_2_java.model.OcorrenciaRepositorio;

import java.util.List;
import java.util.NoSuchElementException;

public class OcorrenciaService {

    public static final String ABERTA = "ABERTA";
    public static final String EM_ANALISE = "EM_ANALISE";
    public static final String EM_ATENDIMENTO = "EM_ATENDIMENTO";
    public static final String RESOLVIDA = "RESOLVIDA";
    public static final String CANCELADA = "CANCELADA";
    public static final List<String> STATUS_VALIDOS =
            List.of(ABERTA, EM_ANALISE, EM_ATENDIMENTO, RESOLVIDA, CANCELADA);

    private final OcorrenciaRepositorio repositorio;
    private final UsuarioService usuarioService;
    private final BairroService bairroService;
    private final CategoriaService categoriaService;

    public OcorrenciaService(OcorrenciaRepositorio repositorio,
                             UsuarioService usuarioService,
                             BairroService bairroService,
                             CategoriaService categoriaService) {
        this.repositorio = repositorio;
        this.usuarioService = usuarioService;
        this.bairroService = bairroService;
        this.categoriaService = categoriaService;
    }

    private void validar(Ocorrencia o) {
        if (o.getDescricao() == null || o.getDescricao().isBlank() || o.getDescricao().length() > 500) {
            throw new IllegalArgumentException("Descricao obrigatoria (ate 500 caracteres)");
        }
        if (o.getLogradouro() == null || o.getLogradouro().isBlank() || o.getLogradouro().length() > 120) {
            throw new IllegalArgumentException("Logradouro obrigatorio (ate 120 caracteres)");
        }
        if (o.getNumero() != null && o.getNumero().length() > 15) {
            throw new IllegalArgumentException("Numero deve ter no maximo 15 caracteres");
        }
        if (o.getReferencia() != null && o.getReferencia().length() > 150) {
            throw new IllegalArgumentException("Referencia deve ter no maximo 150 caracteres");
        }
        if (o.getBairro() == null) {
            throw new IllegalArgumentException("Bairro obrigatorio");
        }
        if (o.getCategoria() == null) {
            throw new IllegalArgumentException("Categoria obrigatoria");
        }
    }

    public Ocorrencia registrar(Ocorrencia ocorrencia) {
        validar(ocorrencia);
        usuarioService.buscarPorId(ocorrencia.getIdUsuario());
        ocorrencia.setBairro(bairroService.buscar(ocorrencia.getBairro().getIdBairro()));
        ocorrencia.setCategoria(categoriaService.buscar(ocorrencia.getCategoria().getIdCategoria()));

        repositorio.registrar(ocorrencia);
        return buscar(ocorrencia.getIdOcorrencia());
    }

    public List<Ocorrencia> listar(String status, String ordenar) {
        String statusFiltro = null;
        if (status != null && !status.isBlank()) {
            statusFiltro = status.trim().toUpperCase();
            if (!STATUS_VALIDOS.contains(statusFiltro)) {
                throw new IllegalArgumentException("Status invalido: " + status);
            }
        }
        boolean porPrioridade = "prioridade".equalsIgnoreCase(ordenar);
        return repositorio.listaOcorrencias(statusFiltro, porPrioridade);
    }

    public Ocorrencia buscar(int id) {
        Ocorrencia ocorrencia = repositorio.buscarOcorrencia(id);
        if (ocorrencia == null) {
            throw new NoSuchElementException("Ocorrencia nao encontrada: " + id);
        }
        return ocorrencia;
    }

    public Ocorrencia atualizar(int id, Ocorrencia o) {
        Ocorrencia existente = buscar(id);
        if (existente.getIdUsuario() != o.getIdUsuario()) {
            throw new IllegalStateException("Somente o autor pode alterar a ocorrencia");
        }
        if (RESOLVIDA.equals(existente.getStatus()) || CANCELADA.equals(existente.getStatus())) {
            throw new IllegalStateException("Ocorrencia " + existente.getStatus() + " nao pode mais ser alterada");
        }
        validar(o);

        existente.setBairro(bairroService.buscar(o.getBairro().getIdBairro()));
        existente.setCategoria(categoriaService.buscar(o.getCategoria().getIdCategoria()));
        existente.setDescricao(o.getDescricao());
        existente.setLogradouro(o.getLogradouro());
        existente.setNumero(o.getNumero());
        existente.setReferencia(o.getReferencia());

        repositorio.atualizar(existente);
        return buscar(id);
    }

    public void excluir(int id, int idUsuario) {
        Ocorrencia existente = buscar(id);
        if (existente.getIdUsuario() != idUsuario) {
            throw new IllegalStateException("Somente o autor pode excluir a ocorrencia");
        }
        if (!ABERTA.equals(existente.getStatus())) {
            throw new IllegalStateException("So e possivel excluir ocorrencias ABERTAS");
        }
        if (existente.getQtdConfirmacoes() > 0) {
            throw new IllegalStateException("Ocorrencia com confirmacoes nao pode ser excluida");
        }
        repositorio.excluir(id);
    }

}
