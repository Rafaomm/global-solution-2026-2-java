package br.com.fiap.global_solution_2026_2_java.infra.dao;

import br.com.fiap.global_solution_2026_2_java.infra.ConnectionFactory;
import br.com.fiap.global_solution_2026_2_java.model.Usuario;
import br.com.fiap.global_solution_2026_2_java.model.UsuarioRepositorio;

import java.sql.*;

public class UsuarioDao implements UsuarioRepositorio {

    private static final String SELECT =
            "SELECT cd_usuario, nm_usuario, ds_email, tp_perfil FROM tb_zela_usuario ";

    private Usuario mapear(ResultSet rs) throws SQLException {
        Usuario u = new Usuario();
        u.setIdUsuario(rs.getInt("cd_usuario"));
        u.setNome(rs.getString("nm_usuario"));
        u.setEmail(rs.getString("ds_email"));
        u.setPerfil(rs.getString("tp_perfil"));
        return u;
    }

    public void cadastrar(Usuario usuario) {
        String sql = "INSERT INTO tb_zela_usuario (cd_usuario, nm_usuario, ds_email, tp_perfil) " +
                "VALUES (sq_tb_zela_usuario.NEXTVAL, ?, ?, ?)";
        try (Connection con = new ConnectionFactory().obterConexao();
             PreparedStatement stmt = con.prepareStatement(sql, new String[]{"cd_usuario"})) {
            stmt.setString(1, usuario.getNome());
            stmt.setString(2, usuario.getEmail());
            stmt.setString(3, usuario.getPerfil());
            stmt.executeUpdate();
            try (ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) usuario.setIdUsuario(rs.getInt(1));
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public Usuario buscarPorEmail(String email) {
        try (Connection con = new ConnectionFactory().obterConexao();
             PreparedStatement stmt = con.prepareStatement(SELECT + "WHERE ds_email = ?")) {
            stmt.setString(1, email);
            try (ResultSet rs = stmt.executeQuery()) {
                return rs.next() ? mapear(rs) : null;
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public Usuario buscarPorId(int id) {
        try (Connection con = new ConnectionFactory().obterConexao();
             PreparedStatement stmt = con.prepareStatement(SELECT + "WHERE cd_usuario = ?")) {
            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                return rs.next() ? mapear(rs) : null;
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
