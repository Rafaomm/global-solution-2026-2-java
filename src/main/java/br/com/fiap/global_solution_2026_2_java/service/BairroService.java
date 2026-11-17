package br.com.fiap.global_solution_2026_2_java.service;

import br.com.fiap.global_solution_2026_2_java.model.Bairro;
import br.com.fiap.global_solution_2026_2_java.model.BairroRanking;
import br.com.fiap.global_solution_2026_2_java.model.BairroRepositorio;

import java.util.List;
import java.util.NoSuchElementException;

public class BairroService {

    private final BairroRepositorio repositorio;

    public BairroService(BairroRepositorio repositorio) {
        this.repositorio = repositorio;
    }

    public List<Bairro> listar() {
        return repositorio.listaBairros();
    }

    public Bairro buscar(int id) {
        Bairro bairro = repositorio.buscarBairro(id);
        if (bairro == null) {
            throw new NoSuchElementException("Bairro nao encontrado: " + id);
        }
        return bairro;
    }

    public List<BairroRanking> ranking() {
        return repositorio.ranking();
    }
}
