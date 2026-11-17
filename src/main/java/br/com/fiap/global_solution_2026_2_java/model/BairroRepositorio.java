package br.com.fiap.global_solution_2026_2_java.model;

import java.util.List;

public interface BairroRepositorio {
    List<Bairro> listaBairros();
    Bairro buscarBairro(int id);
    List<BairroRanking> ranking();
}
