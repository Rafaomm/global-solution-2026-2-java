package br.com.fiap.global_solution_2026_2_java.infra.dao;

import br.com.fiap.global_solution_2026_2_java.infra.ConnectionFactory;
import br.com.fiap.global_solution_2026_2_java.model.Bairro;
import br.com.fiap.global_solution_2026_2_java.model.Cidadao;
import br.com.fiap.global_solution_2026_2_java.model.CidadaoRepositorio;

import java.sql.*;
import java.time.LocalDate;

public class CidadaoDao implements CidadaoRepositorio {

    private static final String left_join = "SELECT c.id_cidadao, c.nome, c.email, c.senha, c.id_bairro, c.data_cadastro, " +
                    "b.nome_bairro, b.nome_cidade, b.uf " +
                    "FROM tb_cidadao c " +
                    "LEFT JOIN tb_bairro b ON b.id_bairro = c.id_bairro ";

    private Cidadao mapear(ResultSet rs) throws SQLException {
        Cidadao c = new Cidadao();
        c.setIdCidadao(rs.getInt("id_cidadao"));
        c.setNomeCidadao(rs.getString("nome"));
        c.setEmailCidadao(rs.getString("email"));
        c.setSenha(rs.getString("senha"));
        c.setDataCadastro(rs.getDate("data_cadastro").toLocalDate());

        int idBairro = rs.getInt("id_bairro");
        if (!rs.wasNull()) {
            Bairro b = new Bairro();
            b.setIdBairro(idBairro);
            b.setNomeBairro(rs.getString("nome_bairro"));
            b.setNomeCidade(rs.getString("nome_cidade"));
            b.setUf(rs.getString("uf"));
            c.setBairro(b);
        }
        return c;
    }

    public void cadastrar(Cidadao cidadao) {
        String sqlInsert = "INSERT INTO tb_cidadao(nome, email, senha, id_bairro)" +
                "VALUES(?,?,?,?,?)";
        try(Connection conexao = new ConnectionFactory().obterConexao();
            PreparedStatement inserir = conexao.prepareStatement(sqlInsert, new String[]{"id_cidadao"}))
        {
            inserir.setString(1, cidadao.getNomeCidadao());
            inserir.setString(2, cidadao.getEmailCidadao());
            inserir.setString(3,cidadao.getSenha());
            if (cidadao.getBairro() != null) {
                inserir.setInt(4, cidadao.getBairro().getIdBairro());
            } else {
                inserir.setNull(4, Types.NUMERIC);
            }
            inserir.execute();
            try (ResultSet rs = inserir.getGeneratedKeys()) {
                if (rs.next()) {
                    cidadao.setIdCidadao(rs.getInt(1));
                }
            }
            cidadao.setDataCadastro(LocalDate.now());
        }catch(SQLException e){
            throw new RuntimeException(e);
        }
    }

    public Cidadao buscarPorEmail(String email) {
        String sqlSelect = left_join + "WHERE c.email = ?";
        try(Connection conexao = new ConnectionFactory().obterConexao();
            PreparedStatement stmt = conexao.prepareStatement(sqlSelect))
        {
            stmt.setString(1, email);
            try (ResultSet rs = stmt.executeQuery()) {
                return rs.next() ? mapear(rs) : null;
            }
        }catch(SQLException e){
            throw new RuntimeException(e);
        }
    }

    public Cidadao buscarPorId(int id) {
        String sqlSelect = left_join + "WHERE c.id_cidadao = ?";
        try (Connection conexao = new ConnectionFactory().obterConexao();
             PreparedStatement stmt = conexao.prepareStatement(sqlSelect)) {
            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                return rs.next() ? mapear(rs) : null;
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
