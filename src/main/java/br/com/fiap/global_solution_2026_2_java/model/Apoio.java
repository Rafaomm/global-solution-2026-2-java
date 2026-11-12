package br.com.fiap.global_solution_2026_2_java.model;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.LocalDateTime;

public class Apoio {

    @JsonProperty
    private int idApoio;
    private Ocorrencia ocorrencia;
    private int idCidadao;
    private LocalDateTime dataApoio;


    public void setIdApoio(int idApoio) {
        this.idApoio = idApoio;
    }

    public Ocorrencia getOcorrencia() {
        return ocorrencia;
    }

    public void setOcorrencia(Ocorrencia ocorrencia) {
        this.ocorrencia = ocorrencia;
    }

    public int getIdCidadao() {
        return idCidadao;
    }

    public void setIdCidadao(int idCidadao) {
        this.idCidadao = idCidadao;
    }

    public LocalDateTime getDataApoio() {
        return dataApoio;
    }

    public void setDataApoio(LocalDateTime dataApoio) {
        this.dataApoio = dataApoio;
    }
}
