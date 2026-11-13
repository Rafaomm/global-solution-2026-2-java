package br.com.fiap.global_solution_2026_2_java.model;

import java.time.LocalDate;

public class Cidadao {

    private int idCidadao;
    private String nomeCidadao;
    private String emailCidadao;
    private String senha;
    private Bairro bairro;
    private LocalDate dataCadastro;


    public int getIdCidadao() {
        return idCidadao;
    }

    public void setIdCidadao(int idCidadao) {
        this.idCidadao = idCidadao;
    }

    public String getNomeCidadao() {
        return nomeCidadao;
    }

    public void setNomeCidadao(String nomeCidadao) {
        this.nomeCidadao = nomeCidadao;
    }

    public String getEmailCidadao() {
        return emailCidadao;
    }

    public void setEmailCidadao(String emailCidadao) {
        this.emailCidadao = emailCidadao;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

    public Bairro getBairro() {
        return bairro;
    }

    public void setBairro(Bairro bairro) {
        this.bairro = bairro;
    }

    public LocalDate getDataCadastro() {
        return dataCadastro;
    }

    public void setDataCadastro(LocalDate dataCadastro) {
        this.dataCadastro = dataCadastro;
    }
}
