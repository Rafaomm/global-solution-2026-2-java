package br.com.fiap.global_solution_2026_2_java.model;

import com.fasterxml.jackson.annotation.JsonProperty;

public class Bairro {

    private int idBairro;
    @JsonProperty
    private String nome;

    public int getIdBairro() { return idBairro; }
    public void setIdBairro(int idBairro) { this.idBairro = idBairro; }

    public void setNome(String nome) { this.nome = nome; }
}
