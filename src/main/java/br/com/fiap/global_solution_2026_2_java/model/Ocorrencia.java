package br.com.fiap.global_solution_2026_2_java.model;

import java.time.LocalDateTime;

public class Ocorrencia {

    private int idOcorrencia;
    private String titulo;
    private String descricaoOcorrencia;
    private String descricaoEndereco;
    private String statusOcorrencia;
    private LocalDateTime dataRegistro;
    private int idCidadao;
    private Bairro bairro;
    private Categoria categoria;


    public int getIdOcorrencia() {
        return idOcorrencia;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getDescricaoOcorrencia() {
        return descricaoOcorrencia;
    }

    public String getDescricaoEndereco() {
        return descricaoEndereco;
    }

    public String getStatusOcorrencia() {
        return statusOcorrencia;
    }

    public LocalDateTime getDataRegistro() {
        return dataRegistro;
    }

    public int getIdCidadao() {
        return idCidadao;
    }

    public Bairro getBairro() {
        return bairro;
    }

    public Categoria getCategoria() {
        return categoria;
    }
}
