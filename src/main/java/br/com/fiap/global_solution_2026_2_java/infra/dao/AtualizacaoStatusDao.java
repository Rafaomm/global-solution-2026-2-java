package br.com.fiap.global_solution_2026_2_java.infra.dao;

import br.com.fiap.global_solution_2026_2_java.infra.ConnectionFactory;
import br.com.fiap.global_solution_2026_2_java.model.AtualizacaoStatus;
import br.com.fiap.global_solution_2026_2_java.model.AtualizacaoStatusRepositorio;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class AtualizacaoStatusDao implements AtualizacaoStatusRepositorio {

    private AtualizacaoStatus mapear(ResultSet rs) throws SQLException {
        AtualizacaoStatus a = new AtualizacaoStatus();
        a.setIdAtualizacao(rs.getInt("id_atualizacao"));
        a.setIdOcorrencia(rs.getInt("id_ocorrencia"));
        a.setIdOrgao(rs.getInt("id_orgao"));
        a.setStatusAnterior(rs.getString("status_anterior"));   // pode ser null
        a.setStatusNovo(rs.getString("status_novo"));
        a.setAtualizacao(rs.getString("atualizacao"));
        a.setDataAtualizacao(rs.getTimestamp("data_atualizacao").toLocalDateTime());
        return a;
    }

    public void registrar(AtualizacaoStatus a) {
        String insert =
                "INSERT INTO tb_atualizacao_status " +
                        "(id_ocorrencia, id_orgao, status_anterior, status_novo, atualizacao) " +
                        "SELECT o.id_ocorrencia, c.id_orgao, o.status, ?, ? " +
                        "FROM tb_ocorrencia o JOIN tb_categoria c ON c.id_categoria = o.id_categoria " +
                        "WHERE o.id_ocorrencia = ?";
        String update = "UPDATE tb_ocorrencia SET status = ? WHERE id_ocorrencia = ?";

        try (Connection con = new ConnectionFactory().obterConexao()) {
            try {
                con.setAutoCommit(false);
                try (PreparedStatement ins = con.prepareStatement(insert, new String[]{"id_atualizacao"})) {
                    ins.setString(1, a.getStatusNovo());
                    ins.setString(2, a.getAtualizacao());
                    ins.setInt(3, a.getIdOcorrencia());
                    if (ins.executeUpdate() == 0)
                        throw new IllegalArgumentException("Ocorrencia nao encontrada");
                    try (ResultSet rs = ins.getGeneratedKeys()) {
                        if (rs.next()) a.setIdAtualizacao(rs.getInt(1));
                    }
                }
                try (PreparedStatement upd = con.prepareStatement(update)) {
                    upd.setString(1, a.getStatusNovo());
                    upd.setInt(2, a.getIdOcorrencia());
                    upd.executeUpdate();
                }
                con.commit();
            } catch (SQLException | RuntimeException e) {
                con.rollback();
                throw e;
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public AtualizacaoStatus buscarAtualizacaoStatus(int id) {
        String sql = "SELECT * FROM tb_atualizacao_status WHERE id_atualizacao = ?";
        try (Connection con = new ConnectionFactory().obterConexao();
             PreparedStatement stmt = con.prepareStatement(sql)) {
            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                return rs.next() ? mapear(rs) : null;
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<AtualizacaoStatus> listarPorOcorrencia(int idOcorrencia) {
        String sql = "SELECT * FROM tb_atualizacao_status " +
                "WHERE id_ocorrencia = ? ORDER BY data_atualizacao, id_atualizacao";
        List<AtualizacaoStatus> lista = new ArrayList<>();
        try (Connection con = new ConnectionFactory().obterConexao();
             PreparedStatement stmt = con.prepareStatement(sql)) {
            stmt.setInt(1, idOcorrencia);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) lista.add(mapear(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return lista;
    }
}
