package br.com.fiap.global_solution_2026_2_java.model;

public class BairroRanking {

    private int idBairro;
    private String nome;
    private int totalOcorrencias;
    private int totalAbertas;

    public int getIdBairro() { return idBairro; }
    public void setIdBairro(int idBairro) { this.idBairro = idBairro; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public int getTotalOcorrencias() { return totalOcorrencias; }
    public void setTotalOcorrencias(int totalOcorrencias) { this.totalOcorrencias = totalOcorrencias; }

    public int getTotalAbertas() { return totalAbertas; }
    public void setTotalAbertas(int totalAbertas) { this.totalAbertas = totalAbertas; }
}
