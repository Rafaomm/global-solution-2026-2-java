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
        c.setIdCategoria(rs.getInt("id_categoria"));
        c.setNomeCategoria(rs.getString("nome"));
        c.setDescricaoCategoria(rs.getString("descricao"));
        c.setIdOrgao(rs.getInt("id_orgao"));
        return c;
    }

    public List<Categoria> listaCategorias() {
        List<Categoria> categorias = new ArrayList<>();
        String select = "SELECT * FROM tb_categoria ORDER BY nome";
        try(Connection conexao = new ConnectionFactory().obterConexao();
            PreparedStatement stmt = conexao.prepareStatement(select))
        {
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                categorias.add(mapear(rs));
            }
        }catch(SQLException e){
            throw new RuntimeException(e);
        }
        return categorias;
    }

    public Categoria buscarCategoria(int id) {
        String select = "SELECT * FROM tb_categoria WHERE id_categoria = ?";
        try(Connection conexao = new ConnectionFactory().obterConexao();
            PreparedStatement stmt = conexao.prepareStatement(select))
        {
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return mapear(rs);
            }
        }catch(SQLException e){
            throw new RuntimeException(e);
        }
        return null;
    }
}
