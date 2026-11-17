package br.com.fiap.global_solution_2026_2_java.infra.dao;

import br.com.fiap.global_solution_2026_2_java.infra.ConnectionFactory;
import br.com.fiap.global_solution_2026_2_java.model.Categoria;
import br.com.fiap.global_solution_2026_2_java.model.CategoriaRepositorio;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class CategoriaDao implements CategoriaRepositorio {

    private Categoria mapear(ResultSet rs) throws SQLException {
        Categoria c = new Categoria();
        c.setIdCategoria(rs.getInt("cd_categoria"));
        c.setNome(rs.getString("nm_categoria"));
        c.setGravidade(rs.getInt("nr_gravidade"));
        return c;
    }

    public List<Categoria> listaCategorias() {
        List<Categoria> categorias = new ArrayList<>();
        String sql = "SELECT cd_categoria, nm_categoria, nr_gravidade FROM tb_zela_categoria ORDER BY nm_categoria";
        try (Connection con = new ConnectionFactory().obterConexao();
             PreparedStatement stmt = con.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) categorias.add(mapear(rs));
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return categorias;
    }

    public Categoria buscarCategoria(int id) {
        String sql = "SELECT cd_categoria, nm_categoria, nr_gravidade FROM tb_zela_categoria WHERE cd_categoria = ?";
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
}
