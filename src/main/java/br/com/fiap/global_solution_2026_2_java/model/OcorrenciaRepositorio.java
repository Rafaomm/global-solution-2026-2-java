package br.com.fiap.global_solution_2026_2_java.model;

public interface OcorrenciaRepositorio {
    void registrar(Ocorrencia ocorrencia);
    void atualizar(Ocorrencia ocorrencia);
    void excluir(int id);
}
