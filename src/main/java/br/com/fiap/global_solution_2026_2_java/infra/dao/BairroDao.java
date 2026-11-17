package br.com.fiap.global_solution_2026_2_java.infra.dao;

import br.com.fiap.global_solution_2026_2_java.infra.ConnectionFactory;
import br.com.fiap.global_solution_2026_2_java.model.Bairro;
import br.com.fiap.global_solution_2026_2_java.model.BairroRanking;
import br.com.fiap.global_solution_2026_2_java.model.BairroRepositorio;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class BairroDao implements BairroRepositorio {

    private Bairro mapear(ResultSet rs) throws SQLException {
        Bairro b = new Bairro();
        b.setIdBairro(rs.getInt("cd_bairro"));
        b.setNome(rs.getString("nm_bairro"));
        return b;
    }

    public List<Bairro> listaBairros() {
        List<Bairro> bairros = new ArrayList<>();
        String sql = "SELECT cd_bairro, nm_bairro FROM tb_zela_bairro ORDER BY nm_bairro";
        try (Connection con = new ConnectionFactory().obterConexao();
             PreparedStatement stmt = con.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) bairros.add(mapear(rs));
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return bairros;
    }

    public Bairro buscarBairro(int id) {
        String sql = "SELECT cd_bairro, nm_bairro FROM tb_zela_bairro WHERE cd_bairro = ?";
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

    public List<BairroRanking> ranking() {
        List<BairroRanking> lista = new ArrayList<>();
        String sql = "SELECT b.cd_bairro, b.nm_bairro, " +
                "       COUNT(o.cd_ocorrencia) AS total, " +
                "       COUNT(CASE WHEN o.st_ocorrencia IN ('ABERTA','EM_ANALISE','EM_ATENDIMENTO') " +
                "                  THEN 1 END) AS abertas " +
                "FROM tb_zela_bairro b " +
                "LEFT JOIN tb_zela_ocorrencia o ON o.cd_bairro = b.cd_bairro " +
                "GROUP BY b.cd_bairro, b.nm_bairro " +
                "ORDER BY total DESC, b.nm_bairro";
        try (Connection con = new ConnectionFactory().obterConexao();
             PreparedStatement stmt = con.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                BairroRanking r = new BairroRanking();
                r.setIdBairro(rs.getInt("cd_bairro"));
                r.setNome(rs.getString("nm_bairro"));
                r.setTotalOcorrencias(rs.getInt("total"));
                r.setTotalAbertas(rs.getInt("abertas"));
                lista.add(r);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return lista;
    }
}
