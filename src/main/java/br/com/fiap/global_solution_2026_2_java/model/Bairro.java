package br.com.fiap.global_solution_2026_2_java.model;

import com.fasterxml.jackson.annotation.JsonProperty;

public class Bairro {

    private int idBairro;
    @JsonProperty
    private String nomeBairro;
    @JsonProperty
    private String nomeCidade;
    @JsonProperty
    private String uf;

    public int getIdBairro() {
        return idBairro;
    }

    public void setIdBairro(int idBairro) {
        this.idBairro = idBairro;
    }

    public void setNomeBairro(String nomeBairro) {
        this.nomeBairro = nomeBairro;
    }

    public void setNomeCidade(String nomeCidade) {
        this.nomeCidade = nomeCidade;
    }

    public void setUf(String uf) {
        this.uf = uf;
    }
}
