package br.com.fiap.global_solution_2026_2_java.model;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.LocalDateTime;

public class Ocorrencia {

    private int idOcorrencia;
    private int idUsuario;
    private Bairro bairro;
    private Categoria categoria;
    private String descricao;
    private String logradouro;
    private String numero;
    private String referencia;
    @JsonProperty
    private LocalDateTime dataAbertura;
    private String status;
    @JsonProperty
    private LocalDateTime dataResolucao;
    private int qtdConfirmacoes;
    @JsonProperty
    private int prioridade;

    public int getIdOcorrencia() { return idOcorrencia; }
    public void setIdOcorrencia(int idOcorrencia) { this.idOcorrencia = idOcorrencia; }

    public int getIdUsuario() { return idUsuario; }
    public void setIdUsuario(int idUsuario) { this.idUsuario = idUsuario; }

    public Bairro getBairro() { return bairro; }
    public void setBairro(Bairro bairro) { this.bairro = bairro; }

    public Categoria getCategoria() { return categoria; }
    public void setCategoria(Categoria categoria) { this.categoria = categoria; }

    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }

    public String getLogradouro() { return logradouro; }
    public void setLogradouro(String logradouro) { this.logradouro = logradouro; }

    public String getNumero() { return numero; }
    public void setNumero(String numero) { this.numero = numero; }

    public String getReferencia() { return referencia; }
    public void setReferencia(String referencia) { this.referencia = referencia; }

    public void setDataAbertura(LocalDateTime dataAbertura) { this.dataAbertura = dataAbertura; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public void setDataResolucao(LocalDateTime dataResolucao) { this.dataResolucao = dataResolucao; }

    public int getQtdConfirmacoes() {
        return qtdConfirmacoes;
    }

    public void setQtdConfirmacoes(int qtdConfirmacoes) { this.qtdConfirmacoes = qtdConfirmacoes; }

    public void setPrioridade(int prioridade) { this.prioridade = prioridade; }
}
