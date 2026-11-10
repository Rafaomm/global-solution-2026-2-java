package br.com.fiap.global_solution_2026_2_java.model;

import java.time.LocalDateTime;

public class AtualizacaoStatus {

    private int idAtualizacao;
    private Ocorrencia ocorrencia;
    private String status;
    private String comentario;
    private LocalDateTime dataAtualizacao;


    public int getIdAtualizacao() {
        return idAtualizacao;
    }

    public Ocorrencia getOcorrencia() {
        return ocorrencia;
    }

    public String getStatus() {
        return status;
    }

    public String getComentario() {
        return comentario;
    }

    public LocalDateTime getDataAtualizacao() {
        return dataAtualizacao;
    }
}
