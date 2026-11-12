package br.com.fiap.global_solution_2026_2_java.model;

import java.time.LocalDateTime;

public class Apoio {

    private int idApoio;
    private Ocorrencia ocorrencia;
    private int idCidadao;
    private LocalDateTime dataApoio;



    public int getIdApoio() {
        return idApoio;
    }

    public Ocorrencia getOcorrencia() {
        return ocorrencia;
    }

    public int getIdCidadao() {
        return idCidadao;
    }

    public LocalDateTime getDataApoio() {
        return dataApoio;
    }

}
