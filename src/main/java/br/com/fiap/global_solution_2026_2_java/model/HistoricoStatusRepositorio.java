package br.com.fiap.global_solution_2026_2_java.model;

import java.util.List;

public interface HistoricoStatusRepositorio {
    void registrar(HistoricoStatus historicoStatus);
    HistoricoStatus buscarHistorico(int id);
    List<HistoricoStatus> listarPorOcorrencia(int idOcorrencia);
}
