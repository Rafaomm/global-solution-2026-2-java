package br.com.fiap.global_solution_2026_2_java.model;

import com.fasterxml.jackson.annotation.JsonProperty;

public class Categoria {

    private int idCategoria;
    @JsonProperty
    private String nome;
    @JsonProperty
    private int gravidade;

    public int getIdCategoria() { return idCategoria; }
    public void setIdCategoria(int idCategoria) { this.idCategoria = idCategoria; }

    public void setNome(String nome) { this.nome = nome; }

    public void setGravidade(int gravidade) { this.gravidade = gravidade; }

}
