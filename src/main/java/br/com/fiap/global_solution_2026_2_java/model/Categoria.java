package br.com.fiap.global_solution_2026_2_java.model;

import com.fasterxml.jackson.annotation.JsonProperty;

public class Categoria {

    private int idCategoria;
    @JsonProperty
    private String nomeCategoria;
    @JsonProperty
    private String descricaoCategoria;
    @JsonProperty
    private int idOrgao;

    public int getIdCategoria() {
        return idCategoria;
    }

    public void setIdCategoria(int idCategoria) {
        this.idCategoria = idCategoria;
    }

    public void setNomeCategoria(String nomeCategoria) {
        this.nomeCategoria = nomeCategoria;
    }

    public void setDescricaoCategoria(String descricaoCategoria) {
        this.descricaoCategoria = descricaoCategoria;
    }

    public void setIdOrgao(int idOrgao) {
        this.idOrgao = idOrgao;
    }

}
