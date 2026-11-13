package br.com.fiap.global_solution_2026_2_java.infra.dao;

import br.com.fiap.global_solution_2026_2_java.infra.ConnectionFactory;
import br.com.fiap.global_solution_2026_2_java.model.Bairro;
import br.com.fiap.global_solution_2026_2_java.model.Categoria;
import br.com.fiap.global_solution_2026_2_java.model.Ocorrencia;
import br.com.fiap.global_solution_2026_2_java.model.OcorrenciaRepositorio;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class OcorrenciaDao implements OcorrenciaRepositorio {

    private static final String selectJoin =
            "SELECT o.id_ocorrencia, o.id_cidadao, o.titulo, o.descricao, o.endereco, " +
                    "       o.status, o.data_registro, " +
                    "       b.id_bairro, b.nome_bairro, b.nome_cidade, b.uf, " +
                    "       c.id_categoria, c.nome AS nome_categoria, " +
                    "       c.descricao AS descricao_categoria, c.id_orgao, " +
                    "       (SELECT COUNT(*) FROM tb_apoio a WHERE a.id_ocorrencia = o.id_ocorrencia) AS qtd_apoio " +
                    "FROM tb_ocorrencia o " +
                    "JOIN tb_bairro b    ON b.id_bairro    = o.id_bairro " +
                    "JOIN tb_categoria c ON c.id_categoria = o.id_categoria ";

    private Ocorrencia mapear(ResultSet rs) throws SQLException {
        Bairro b = new Bairro();
        b.setIdBairro(rs.getInt("id_bairro"));
        b.setNomeBairro(rs.getString("nome_bairro"));
        b.setNomeCidade(rs.getString("nome_cidade"));
        b.setUf(rs.getString("uf"));

        Categoria c = new Categoria();
        c.setIdCategoria(rs.getInt("id_categoria"));
        c.setNomeCategoria(rs.getString("nome_categoria"));
        c.setDescricaoCategoria(rs.getString("descricao_categoria"));
        c.setIdOrgao(rs.getInt("id_orgao"));

        Ocorrencia o = new Ocorrencia();
        o.setIdOcorrencia(rs.getInt("id_ocorrencia"));
        o.setIdCidadao(rs.getInt("id_cidadao"));
        o.setTitulo(rs.getString("titulo"));
        o.setDescricao(rs.getString("descricao"));
        o.setEndereco(rs.getString("endereco"));
        o.setStatus(rs.getString("status"));
        o.setDataRegistro(rs.getTimestamp("data_registro").toLocalDateTime());
        o.setQtdApoio(rs.getInt("qtd_apoio"));
        o.setBairro(b);
        o.setCategoria(c);
        return o;
    }

    public void registrar(Ocorrencia ocorrencia) {
        String insert = "INSERT INTO tb_ocorrencia (id_cidadao, id_bairro, id_categoria, titulo, descricao, endereco)" +
                "VALUES (?, ?, ?, ?, ?, ?)";
        try(Connection conexao = new ConnectionFactory().obterConexao();
            PreparedStatement stmt = conexao.prepareStatement(insert, new String[]{"id_ocorrencia"}))
        {
            stmt.setInt(1,ocorrencia.getIdCidadao());
            stmt.setInt(2,ocorrencia.getBairro().getIdBairro());
            stmt.setInt(3,ocorrencia.getCategoria().getIdCategoria());
            stmt.setString(4,ocorrencia.getTitulo());
            stmt.setString(5, ocorrencia.getDescricao());
            stmt.setString(6, ocorrencia.getEndereco());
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
        String select = "SELECT * FROM tb_ocorrencia";
        try(Connection conexao = new ConnectionFactory().obterConexao();
            PreparedStatement stmt = conexao.prepareStatement(select))
        {
            ResultSet rs = stmt.executeQuery();
            while(rs.next()){
                ocorrencias.add(mapear(rs));
            }
        }catch(SQLException e){
            throw new RuntimeException(e);
        }
        return ocorrencias;
    }

    public Ocorrencia buscarOcorrencia(int id) {
        try (Connection con = new ConnectionFactory().obterConexao();
             PreparedStatement stmt = con.prepareStatement(selectJoin + "WHERE o.id_ocorrencia = ?")) {
            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                return rs.next() ? mapear(rs) : null;
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void atualizar(Ocorrencia o) {
        String sql = "UPDATE tb_ocorrencia SET id_bairro=?, id_categoria=?, titulo=?, " +
                "descricao=?, endereco=? WHERE id_ocorrencia=?";
        try (Connection con = new ConnectionFactory().obterConexao();
             PreparedStatement stmt = con.prepareStatement(sql)) {
            stmt.setInt(1, o.getBairro().getIdBairro());
            stmt.setInt(2, o.getCategoria().getIdCategoria());
            stmt.setString(3, o.getTitulo());
            stmt.setString(4, o.getDescricao());
            stmt.setString(5, o.getEndereco());
            stmt.setInt(6, o.getIdOcorrencia());
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void excluir(int id) {
        try (Connection con = new ConnectionFactory().obterConexao()) {
            try {
                con.setAutoCommit(false);
                executar(con, "DELETE FROM tb_apoio WHERE id_ocorrencia = ?", id);
                executar(con, "DELETE FROM tb_atualizacao_status WHERE id_ocorrencia = ?", id);
                executar(con, "DELETE FROM tb_ocorrencia WHERE id_ocorrencia = ?", id);
                con.commit();
            } catch (SQLException | RuntimeException e) {
                con.rollback();
                throw e;
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    private void executar(Connection con, String sql, int id) throws SQLException {
        try (PreparedStatement stmt = con.prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
    }
}
