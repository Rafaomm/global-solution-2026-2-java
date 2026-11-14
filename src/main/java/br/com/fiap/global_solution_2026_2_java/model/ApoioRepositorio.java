package br.com.fiap.global_solution_2026_2_java.model;

public interface ApoioRepositorio {
    void registrar(Apoio apoio);
    Apoio buscarApoio(int id);
    void remover(int id);
    boolean existe(int idOcorrencia, int idCidadao);
}
