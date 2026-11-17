package br.com.fiap.global_solution_2026_2_java.service;

import br.com.fiap.global_solution_2026_2_java.model.Usuario;
import br.com.fiap.global_solution_2026_2_java.model.UsuarioRepositorio;

import java.util.NoSuchElementException;

public class UsuarioService {

    private final UsuarioRepositorio repositorio;

    public UsuarioService(UsuarioRepositorio repositorio) {
        this.repositorio = repositorio;
    }

    public Usuario cadastrar(Usuario u) {
        if (u.getNome() == null || u.getNome().isBlank() || u.getNome().length() > 100) {
            throw new IllegalArgumentException("Nome obrigatorio (ate 100 caracteres)");
        }
        if (u.getEmail() == null || !u.getEmail().contains("@") || u.getEmail().length() > 150) {
            throw new IllegalArgumentException("Preencha um e-mail valido (ate 150 caracteres)");
        }

        String emailFormatado = u.getEmail().trim().toLowerCase();
        if (repositorio.buscarPorEmail(emailFormatado) != null) {
            throw new IllegalStateException("E-mail ja cadastrado");
        }

        u.setNome(u.getNome().trim());
        u.setEmail(emailFormatado);
        u.setPerfil(Usuario.MORADOR);
        repositorio.cadastrar(u);
        return u;
    }

    public Usuario login(String email) {
        if (email == null || email.isBlank()) {
            throw new IllegalArgumentException("Informe o e-mail");
        }
        Usuario usuario = repositorio.buscarPorEmail(email.trim().toLowerCase());
        if (usuario == null) {
            throw new NoSuchElementException("Usuario nao encontrado para o e-mail informado");
        }
        return usuario;
    }

    public Usuario buscarPorId(int id) {
        Usuario usuario = repositorio.buscarPorId(id);
        if (usuario == null) {
            throw new NoSuchElementException("Usuario nao encontrado: " + id);
        }
        return usuario;
    }
}
