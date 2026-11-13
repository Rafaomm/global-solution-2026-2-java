package br.com.fiap.global_solution_2026_2_java.model;

import java.util.List;

public interface AtualizacaoStatusRepositorio {
    void registrar(AtualizacaoStatus atualizacaoStatus);
    AtualizacaoStatus buscarAtualizacaoStatus(int id);
    List<AtualizacaoStatus> listar();
    void atualizar(AtualizacaoStatus atualizacaoStatus);
    void remover(int id);
}
