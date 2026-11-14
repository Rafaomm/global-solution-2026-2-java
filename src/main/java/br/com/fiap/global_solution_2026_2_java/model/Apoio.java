package br.com.fiap.global_solution_2026_2_java.model;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.LocalDateTime;

public class Apoio {

    private int idApoio;
    private int idOcorrencia;
    private int idCidadao;
    @JsonProperty
    private LocalDateTime dataApoio;

    public int getIdApoio() {
        return idApoio;
    }

    public void setIdApoio(int idApoio) {
        this.idApoio = idApoio;
    }

    public int getIdOcorrencia() {
        return idOcorrencia;
    }

    public void setIdOcorrencia(int idOcorrencia) {
        this.idOcorrencia = idOcorrencia;
    }

    public int getIdCidadao() {
        return idCidadao;
    }

    public void setIdCidadao(int idCidadao) {
        this.idCidadao = idCidadao;
    }

    public void setDataApoio(LocalDateTime dataApoio) {
        this.dataApoio = dataApoio;
    }
}
