package br.com.fiap.global_solution_2026_2_java.infra.dao;

import br.com.fiap.global_solution_2026_2_java.infra.ConnectionFactory;
import br.com.fiap.global_solution_2026_2_java.model.Apoio;
import br.com.fiap.global_solution_2026_2_java.model.ApoioRepositorio;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ApoioDao implements ApoioRepositorio {

    private Apoio mapear(ResultSet rs) throws SQLException {
        Apoio a = new Apoio();
        a.setIdApoio(rs.getInt("id_apoio"));
        a.setIdOcorrencia(rs.getInt("id_ocorrencia"));
        a.setIdCidadao(rs.getInt("id_cidadao"));
        a.setDataApoio(rs.getTimestamp("data_apoio").toLocalDateTime());
        return a;
    }

    public void registrar(Apoio apoio) {
        String sql = "INSERT INTO tb_apoio (id_ocorrencia, id_cidadao) VALUES (?, ?)";
        try (Connection con = new ConnectionFactory().obterConexao();
             PreparedStatement stmt = con.prepareStatement(sql, new String[]{"id_apoio"})) {
            stmt.setInt(1, apoio.getIdOcorrencia());
            stmt.setInt(2, apoio.getIdCidadao());
            stmt.executeUpdate();
            try (ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) apoio.setIdApoio(rs.getInt(1));
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public Apoio buscarApoio(int id) {
        try (Connection con = new ConnectionFactory().obterConexao();
             PreparedStatement stmt = con.prepareStatement("SELECT * FROM tb_apoio WHERE id_apoio = ?")) {
            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                return rs.next() ? mapear(rs) : null;
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void remover(int id) {
        try (Connection con = new ConnectionFactory().obterConexao();
             PreparedStatement stmt = con.prepareStatement("DELETE FROM tb_apoio WHERE id_apoio = ?")) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public boolean existe(int idOcorrencia, int idCidadao) {
        String sql = "SELECT 1 FROM tb_apoio WHERE id_ocorrencia = ? AND id_cidadao = ?";
        try (Connection con = new ConnectionFactory().obterConexao();
             PreparedStatement stmt = con.prepareStatement(sql)) {
            stmt.setInt(1, idOcorrencia);
            stmt.setInt(2, idCidadao);
            try (ResultSet rs = stmt.executeQuery()) {
                return rs.next();
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
