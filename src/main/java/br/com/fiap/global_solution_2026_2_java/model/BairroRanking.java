package br.com.fiap.global_solution_2026_2_java.model;

import com.fasterxml.jackson.annotation.JsonProperty;

public class BairroRanking {

    @JsonProperty
    private int idBairro;
    @JsonProperty
    private String nome;
    @JsonProperty
    private int totalOcorrencias;
    @JsonProperty
    private int totalAbertas;

    public void setIdBairro(int idBairro) { this.idBairro = idBairro; }

    public void setNome(String nome) { this.nome = nome; }

    public void setTotalOcorrencias(int totalOcorrencias) { this.totalOcorrencias = totalOcorrencias; }

    public void setTotalAbertas(int totalAbertas) { this.totalAbertas = totalAbertas; }
}
