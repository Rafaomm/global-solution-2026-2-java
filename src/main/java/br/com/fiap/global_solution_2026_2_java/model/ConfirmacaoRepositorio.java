package br.com.fiap.global_solution_2026_2_java.model;

public interface ConfirmacaoRepositorio {
    void registrar(Confirmacao confirmacao);
    boolean existe(int idUsuario, int idOcorrencia);
    void remover(int idUsuario, int idOcorrencia);
}
