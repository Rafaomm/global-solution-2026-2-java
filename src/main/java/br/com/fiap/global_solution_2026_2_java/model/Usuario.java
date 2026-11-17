package br.com.fiap.global_solution_2026_2_java.model;


public class Usuario {

    public static final String MORADOR = "MORADOR";
    public static final String PREFEITURA = "PREFEITURA";

    private int idUsuario;
    private String nome;
    private String email;
    private String perfil;

    public int getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(int idUsuario) { this.idUsuario = idUsuario; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPerfil() { return perfil; }
    public void setPerfil(String perfil) { this.perfil = perfil; }
}
