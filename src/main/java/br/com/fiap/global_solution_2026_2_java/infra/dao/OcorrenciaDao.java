package br.com.fiap.global_solution_2026_2_java.infra.dao;

import br.com.fiap.global_solution_2026_2_java.infra.ConnectionFactory;
import br.com.fiap.global_solution_2026_2_java.model.Categoria;
import br.com.fiap.global_solution_2026_2_java.model.Ocorrencia;
import br.com.fiap.global_solution_2026_2_java.model.OcorrenciaRepositorio;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class OcorrenciaDao implements OcorrenciaRepositorio {

    private Ocorrencia mapear(ResultSet rs) throws SQLException {
        Ocorrencia o = new Ocorrencia();
        o.setIdOcorrencia(rs.getInt("id_categoria"));
        return o;
    }

    public void registrar(Ocorrencia ocorrencia) {
        String insert = "INSERT INTO tb_ocorrencia (id_cidadao, id_bairro, id_categoria, titulo, descricao, endereco, status, data_registro)" +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        try(Connection conexao = new ConnectionFactory().obterConexao();
            PreparedStatement stmt = conexao.prepareStatement(insert, new String[]{"id_ocorrencia"}))
        {
            stmt.setInt(1,ocorrencia.getIdCidadao());
            stmt.setInt(2,ocorrencia.getBairro().getIdBairro());
            stmt.setInt(3,ocorrencia.getCategoria().getIdCategoria());
            stmt.setString(4,ocorrencia.getTitulo());
            stmt.setString(5, ocorrencia.getDescricao());
            stmt.setString(6, ocorrencia.getEndereco());
            stmt.setString(7, ocorrencia.getStatus());
            stmt.setDate(8, Date.valueOf(LocalDate.now()));
            stmt.executeUpdate();
            try (ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) {
                    ocorrencia.setIdOcorrencia(rs.getInt(1));
                }
            }
        }catch(SQLException e){
            throw new RuntimeException(e);
        }
    }

    public List<Ocorrencia> listaOcorrencias() {
        List<Ocorrencia> ocorrencias = new ArrayList<>();

        return ocorrencias;
    }

    public Ocorrencia buscarOcorrencia(int id) {

        return null;
    }

    public void atualizar(Ocorrencia ocorrencia) {

    }

    public void excluir(int id) {
        String update = "UPDATE tb_ocorrencia SET status='RESOLVIDO' where id_ocorrencia=?";
        try(Connection conexao = new ConnectionFactory().obterConexao();
            PreparedStatement stmt = conexao.prepareStatement(update))
        {
            stmt.setInt(1,id);
            stmt.executeUpdate();
        }catch(SQLException e){
            throw new RuntimeException(e);
        }
    }
}
