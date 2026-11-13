package br.com.fiap.global_solution_2026_2_java.model;

public interface CidadaoRepositorio{
    void cadastrar(Cidadao cidadao);
    Cidadao buscarPorEmail(String email);
    Cidadao buscarPorId(int id);
}
