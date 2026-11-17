package br.com.fiap.global_solution_2026_2_java.model;

import java.util.List;

public interface OcorrenciaRepositorio {
    void registrar(Ocorrencia ocorrencia);
    List<Ocorrencia> listaOcorrencias(String status, boolean ordenarPorPrioridade);
    Ocorrencia buscarOcorrencia(int id);
    void atualizar(Ocorrencia ocorrencia);
    void excluir(int id);
}
