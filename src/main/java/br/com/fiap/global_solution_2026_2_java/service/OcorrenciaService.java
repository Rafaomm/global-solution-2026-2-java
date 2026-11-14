package br.com.fiap.global_solution_2026_2_java.service;

import br.com.fiap.global_solution_2026_2_java.model.Ocorrencia;
import br.com.fiap.global_solution_2026_2_java.model.OcorrenciaRepositorio;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

public class OcorrenciaService {

    public static final String ABERTA = "ABERTA";
    public static final String RESOLVIDA = "RESOLVIDA";
    private static final List<String> STATUS_VALIDOS =
            List.of("ABERTA", "EM_ANALISE", "EM_ANDAMENTO", "RESOLVIDA");

    private final OcorrenciaRepositorio repositorio;
    private final CidadaoService cidadaoService;
    private final BairroService bairroService;
    private final CategoriaService categoriaService;

    public OcorrenciaService(OcorrenciaRepositorio repositorio,
                             CidadaoService cidadaoService,
                             BairroService bairroService,
                             CategoriaService categoriaService) {
        this.repositorio = repositorio;
        this.cidadaoService = cidadaoService;
        this.bairroService = bairroService;
        this.categoriaService = categoriaService;
    }

    public Ocorrencia registrar(Ocorrencia ocorrencia) {
        if (ocorrencia.getTitulo() == null || ocorrencia.getTitulo().isBlank() || ocorrencia.getTitulo().length() > 120) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Titulo obrigatorio (ate 120 caracteres)");
        }
        if (ocorrencia.getDescricao() != null && ocorrencia.getDescricao().length() > 500) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Descricao deve ter no maximo 500 caracteres");
        }
        if (ocorrencia.getEndereco() == null || ocorrencia.getEndereco().isBlank() || ocorrencia.getEndereco().length() > 200) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Endereco obrigatorio (ate 200 caracteres)");
        }
        if (ocorrencia.getBairro() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Bairro obrigatorio");
        }
        if (ocorrencia.getCategoria() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Categoria obrigatoria");
        }
        cidadaoService.buscarPorId(ocorrencia.getIdCidadao());
        ocorrencia.setBairro(bairroService.buscar(ocorrencia.getBairro().getIdBairro()));
        ocorrencia.setCategoria(categoriaService.buscar(ocorrencia.getCategoria().getIdCategoria()));

        repositorio.registrar(ocorrencia);
        return buscar(ocorrencia.getIdOcorrencia());
    }

    public List<Ocorrencia> listar(String status) {
        if (status != null && !status.isBlank()) {
            String statusFiltro = status.trim().toUpperCase();
            if (!STATUS_VALIDOS.contains(statusFiltro)) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Status invalido: " + status);
            }
        }
        return repositorio.listaOcorrencias();
    }

    public Ocorrencia buscar(int id) {
        Ocorrencia ocorrencia = repositorio.buscarOcorrencia(id);
        if (ocorrencia == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Ocorrencia nao encontrada: " + id);
        }
        return ocorrencia;
    }

    public Ocorrencia atualizar(int id, Ocorrencia o) {
        Ocorrencia existente = buscar(id);
        if (RESOLVIDA.equals(existente.getStatus())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Ocorrencia resolvida nao pode mais ser alterada");
        }
        if (o == null || o.getBairro() == null || o.getCategoria() == null) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Informe bairro e categoria");
        }
        if (o.getEndereco() == null || o.getEndereco().isBlank() || o.getEndereco().length() > 200) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Endereco obrigatorio (ate 200 caracteres)");
        }

        existente.setBairro(bairroService.buscar(o.getBairro().getIdBairro()));
        existente.setCategoria(categoriaService.buscar(o.getCategoria().getIdCategoria()));
        existente.setEndereco(o.getEndereco());

        repositorio.atualizar(existente);
        return buscar(id);
    }

    public void excluir(int id, int idCidadao) {
        Ocorrencia existente = buscar(id);
        if (existente.getIdCidadao() != idCidadao) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Somente o autor pode excluir a ocorrencia");
        }
        if (!ABERTA.equals(existente.getStatus())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "So e possivel excluir ocorrencias ABERTAS");
        }
        if (existente.getQtdApoio() > 0) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Ocorrencia com apoio nao pode ser excluida");
        }
        repositorio.excluir(id);
    }

}
