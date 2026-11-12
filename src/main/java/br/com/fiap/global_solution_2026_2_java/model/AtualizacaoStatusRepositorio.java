package br.com.fiap.global_solution_2026_2_java.model;

public interface AtualizacaoStatusRepositorio {
    void registrar(AtualizacaoStatus atualizacaoStatus);
    AtualizacaoStatus buscarAtualizacaoStatus(int id);
    void atualizar(AtualizacaoStatus atualizacaoStatus);
    void remover(int id);
}
