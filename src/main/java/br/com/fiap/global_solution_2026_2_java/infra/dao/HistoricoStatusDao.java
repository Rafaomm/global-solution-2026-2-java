package br.com.fiap.global_solution_2026_2_java.infra.dao;

import br.com.fiap.global_solution_2026_2_java.infra.ConnectionFactory;
import br.com.fiap.global_solution_2026_2_java.model.HistoricoStatus;
import br.com.fiap.global_solution_2026_2_java.model.HistoricoStatusRepositorio;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class HistoricoStatusDao implements HistoricoStatusRepositorio {

    private HistoricoStatus mapear(ResultSet rs) throws SQLException {
        HistoricoStatus h = new HistoricoStatus();
        h.setIdHistorico(rs.getInt("cd_historico"));
        h.setIdOcorrencia(rs.getInt("cd_ocorrencia"));
        h.setIdUsuario(rs.getInt("cd_usuario"));
        h.setStatusAnterior(rs.getString("st_anterior"));
        h.setStatusNovo(rs.getString("st_novo"));
        h.setDataAlteracao(rs.getTimestamp("dt_alteracao").toLocalDateTime());
        h.setObservacao(rs.getString("ds_observacao"));
        return h;
    }

    public void registrar(HistoricoStatus h) {
        String sequencia =
                "SELECT sq_tb_zela_historico_status.NEXTVAL FROM DUAL";

        String insert =
                "INSERT INTO tb_zela_historico_status " +
                        "(cd_historico, cd_ocorrencia, cd_usuario, " +
                        "st_anterior, st_novo, dt_alteracao, ds_observacao) " +
                        "SELECT ?, o.cd_ocorrencia, ?, o.st_ocorrencia, ?, SYSDATE, ? " +
                        "FROM tb_zela_ocorrencia o WHERE o.cd_ocorrencia = ?";

        String update =
                "UPDATE tb_zela_ocorrencia SET st_ocorrencia = ?, " +
                        "dt_resolucao = CASE WHEN ? = 'RESOLVIDA' " +
                        "THEN SYSDATE ELSE NULL END " +
                        "WHERE cd_ocorrencia = ?";

        try (Connection con = new ConnectionFactory().obterConexao()) {
            try {
                con.setAutoCommit(false);

                int idHistorico;
                try (PreparedStatement seq = con.prepareStatement(sequencia);
                     ResultSet rs = seq.executeQuery()) {
                    if (!rs.next()) {
                        throw new SQLException(
                                "Não foi possível gerar o ID do histórico");
                    }
                    idHistorico = rs.getInt(1);
                }
                try (PreparedStatement ins = con.prepareStatement(insert)) {
                    ins.setInt(1, idHistorico);
                    ins.setInt(2, h.getIdUsuario());
                    ins.setString(3, h.getStatusNovo());
                    ins.setString(4, h.getObservacao());
                    ins.setInt(5, h.getIdOcorrencia());

                    if (ins.executeUpdate() == 0) {
                        throw new IllegalArgumentException(
                                "Ocorrência não encontrada");
                    }
                }
                try (PreparedStatement upd = con.prepareStatement(update)) {
                    upd.setString(1, h.getStatusNovo());
                    upd.setString(2, h.getStatusNovo());
                    upd.setInt(3, h.getIdOcorrencia());

                    if (upd.executeUpdate() == 0) {
                        throw new IllegalArgumentException(
                                "Ocorrência não encontrada");
                    }
                }
                h.setIdHistorico(idHistorico);
                con.commit();
            } catch (SQLException | RuntimeException e) {
                con.rollback();
                throw e;
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public HistoricoStatus buscarHistorico(int id) {
        try (Connection con = new ConnectionFactory().obterConexao();
             PreparedStatement stmt = con.prepareStatement("SELECT * FROM tb_zela_historico_status WHERE cd_historico = ?")) {
            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                return rs.next() ? mapear(rs) : null;
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public List<HistoricoStatus> listarPorOcorrencia(int idOcorrencia) {
        List<HistoricoStatus> lista = new ArrayList<>();
        try (Connection con = new ConnectionFactory().obterConexao();
             PreparedStatement stmt = con.prepareStatement("SELECT * FROM tb_zela_historico_status WHERE cd_ocorrencia = ?" +
                        " ORDER BY dt_alteracao, cd_historico")) {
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
