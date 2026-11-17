package br.com.fiap.global_solution_2026_2_java.infra.dao;

import br.com.fiap.global_solution_2026_2_java.infra.ConnectionFactory;
import br.com.fiap.global_solution_2026_2_java.model.Confirmacao;
import br.com.fiap.global_solution_2026_2_java.model.ConfirmacaoRepositorio;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ConfirmacaoDao implements ConfirmacaoRepositorio {

    public void registrar(Confirmacao c) {
        String sql = "INSERT INTO tb_zela_confirmacao (cd_usuario, cd_ocorrencia, dt_confirmacao) " +
                "VALUES (?, ?, SYSDATE)";
        try (Connection con = new ConnectionFactory().obterConexao();
             PreparedStatement stmt = con.prepareStatement(sql)) {
            stmt.setInt(1, c.getIdUsuario());
            stmt.setInt(2, c.getIdOcorrencia());
            stmt.executeUpdate();
            c.setDataConfirmacao(java.time.LocalDateTime.now());
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public boolean existe(int idUsuario, int idOcorrencia) {
        String sql = "SELECT 1 FROM tb_zela_confirmacao WHERE cd_usuario = ? AND cd_ocorrencia = ?";
        try (Connection con = new ConnectionFactory().obterConexao();
             PreparedStatement stmt = con.prepareStatement(sql)) {
            stmt.setInt(1, idUsuario);
            stmt.setInt(2, idOcorrencia);
            try (ResultSet rs = stmt.executeQuery()) {
                return rs.next();
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void remover(int idUsuario, int idOcorrencia) {
        String sql = "DELETE FROM tb_zela_confirmacao WHERE cd_usuario = ? AND cd_ocorrencia = ?";
        try (Connection con = new ConnectionFactory().obterConexao();
             PreparedStatement stmt = con.prepareStatement(sql)) {
            stmt.setInt(1, idUsuario);
            stmt.setInt(2, idOcorrencia);
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
