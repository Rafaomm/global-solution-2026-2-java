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

    private static final String SELECT_BASE =
            "SELECT t.*, (t.nr_gravidade * 5 + t.qt_confirmacoes) AS nr_prioridade FROM ( " +
                    "  SELECT o.cd_ocorrencia, o.cd_usuario, o.ds_ocorrencia, o.nm_logradouro, " +
                    "         o.ds_numero, o.ds_referencia, o.dt_abertura, o.st_ocorrencia, o.dt_resolucao, " +
                    "         b.cd_bairro, b.nm_bairro, " +
                    "         c.cd_categoria, c.nm_categoria, c.nr_gravidade, " +
                    "         (SELECT COUNT(*) FROM tb_zela_confirmacao f " +
                    "           WHERE f.cd_ocorrencia = o.cd_ocorrencia) AS qt_confirmacoes " +
                    "  FROM tb_zela_ocorrencia o " +
                    "  JOIN tb_zela_bairro b    ON b.cd_bairro    = o.cd_bairro " +
                    "  JOIN tb_zela_categoria c ON c.cd_categoria = o.cd_categoria " +
                    ") t ";

    private Ocorrencia mapear(ResultSet rs) throws SQLException {
        Bairro b = new Bairro();
        b.setIdBairro(rs.getInt("cd_bairro"));
        b.setNome(rs.getString("nm_bairro"));

        Categoria c = new Categoria();
        c.setIdCategoria(rs.getInt("cd_categoria"));
        c.setNome(rs.getString("nm_categoria"));
        c.setGravidade(rs.getInt("nr_gravidade"));

        Ocorrencia o = new Ocorrencia();
        o.setIdOcorrencia(rs.getInt("cd_ocorrencia"));
        o.setIdUsuario(rs.getInt("cd_usuario"));
        o.setDescricao(rs.getString("ds_ocorrencia"));
        o.setLogradouro(rs.getString("nm_logradouro"));
        o.setNumero(rs.getString("ds_numero"));
        o.setReferencia(rs.getString("ds_referencia"));
        o.setDataAbertura(rs.getTimestamp("dt_abertura").toLocalDateTime());
        o.setStatus(rs.getString("st_ocorrencia"));
        Timestamp resolucao = rs.getTimestamp("dt_resolucao");
        o.setDataResolucao(resolucao == null ? null : resolucao.toLocalDateTime());
        o.setQtdConfirmacoes(rs.getInt("qt_confirmacoes"));
        o.setPrioridade(rs.getInt("nr_prioridade"));
        o.setBairro(b);
        o.setCategoria(c);
        return o;
    }

    /** Insere a ocorrencia ABERTA e o primeiro historico (exigido pelo CHECK de transicao), na mesma transacao. */
    public void registrar(Ocorrencia o) {
        String insertOcorrencia =
                "INSERT INTO tb_zela_ocorrencia (cd_ocorrencia, cd_usuario, cd_bairro, cd_categoria, " +
                        "ds_ocorrencia, nm_logradouro, ds_numero, ds_referencia, dt_abertura, st_ocorrencia) " +
                        "VALUES (sq_tb_zela_ocorrencia.NEXTVAL, ?, ?, ?, ?, ?, ?, ?, SYSDATE, 'ABERTA')";
        String insertHistorico =
                "INSERT INTO tb_zela_historico_status (cd_historico, cd_ocorrencia, cd_usuario, " +
                        "st_anterior, st_novo, dt_alteracao, ds_observacao) " +
                        "VALUES (sq_tb_zela_historico_status.NEXTVAL, ?, ?, NULL, 'ABERTA', SYSDATE, ?)";

        try (Connection con = new ConnectionFactory().obterConexao()) {
            try {
                con.setAutoCommit(false);
                try (PreparedStatement stmt = con.prepareStatement(insertOcorrencia, new String[]{"cd_ocorrencia"})) {
                    stmt.setInt(1, o.getIdUsuario());
                    stmt.setInt(2, o.getBairro().getIdBairro());
                    stmt.setInt(3, o.getCategoria().getIdCategoria());
                    stmt.setString(4, o.getDescricao());
                    stmt.setString(5, o.getLogradouro());
                    stmt.setString(6, o.getNumero());
                    stmt.setString(7, o.getReferencia());
                    stmt.executeUpdate();
                    try (ResultSet rs = stmt.getGeneratedKeys()) {
                        if (rs.next()) o.setIdOcorrencia(rs.getInt(1));
                    }
                }
                try (PreparedStatement stmt = con.prepareStatement(insertHistorico)) {
                    stmt.setInt(1, o.getIdOcorrencia());
                    stmt.setInt(2, o.getIdUsuario());
                    stmt.setString(3, "Ocorrencia registrada pelo morador");
                    stmt.executeUpdate();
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

    public List<Ocorrencia> listaOcorrencias(String status, boolean ordenarPorPrioridade) {
        StringBuilder sql = new StringBuilder(SELECT_BASE);
        boolean filtrar = status != null && !status.isBlank();
        if (filtrar) sql.append("WHERE t.st_ocorrencia = ? ");
        sql.append(ordenarPorPrioridade
                ? "ORDER BY nr_prioridade DESC, t.dt_abertura"
                : "ORDER BY t.dt_abertura DESC");

        List<Ocorrencia> lista = new ArrayList<>();
        try (Connection con = new ConnectionFactory().obterConexao();
             PreparedStatement stmt = con.prepareStatement(sql.toString())) {
            if (filtrar) stmt.setString(1, status.trim().toUpperCase());
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) lista.add(mapear(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return lista;
    }

    public Ocorrencia buscarOcorrencia(int id) {
        try (Connection con = new ConnectionFactory().obterConexao();
             PreparedStatement stmt = con.prepareStatement(SELECT_BASE + "WHERE t.cd_ocorrencia = ?")) {
            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                return rs.next() ? mapear(rs) : null;
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void atualizar(Ocorrencia o) {
        String sql = "UPDATE tb_zela_ocorrencia SET cd_bairro = ?, cd_categoria = ?, ds_ocorrencia = ?, " +
                "nm_logradouro = ?, ds_numero = ?, ds_referencia = ? WHERE cd_ocorrencia = ?";
        try (Connection con = new ConnectionFactory().obterConexao();
             PreparedStatement stmt = con.prepareStatement(sql)) {
            stmt.setInt(1, o.getBairro().getIdBairro());
            stmt.setInt(2, o.getCategoria().getIdCategoria());
            stmt.setString(3, o.getDescricao());
            stmt.setString(4, o.getLogradouro());
            stmt.setString(5, o.getNumero());
            stmt.setString(6, o.getReferencia());
            stmt.setInt(7, o.getIdOcorrencia());
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void excluir(int id) {
        try (Connection con = new ConnectionFactory().obterConexao()) {
            try {
                con.setAutoCommit(false);
                executar(con, "DELETE FROM tb_zela_confirmacao WHERE cd_ocorrencia = ?", id);
                executar(con, "DELETE FROM tb_zela_historico_status WHERE cd_ocorrencia = ?", id);
                executar(con, "DELETE FROM tb_zela_ocorrencia WHERE cd_ocorrencia = ?", id);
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
