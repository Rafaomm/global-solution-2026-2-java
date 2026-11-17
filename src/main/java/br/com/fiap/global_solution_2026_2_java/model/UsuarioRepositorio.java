package br.com.fiap.global_solution_2026_2_java.model;

public interface UsuarioRepositorio{
    void cadastrar(Usuario usuario);
    Usuario buscarPorEmail(String email);
    Usuario buscarPorId(int id);
}
