package br.com.fiap.global_solution_2026_2_java.infra.dao;

import br.com.fiap.global_solution_2026_2_java.infra.ConnectionFactory;
import br.com.fiap.global_solution_2026_2_java.model.Bairro;
import br.com.fiap.global_solution_2026_2_java.model.BairroRepositorio;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class BairroDao implements BairroRepositorio {

    private Bairro mapear(ResultSet rs) throws SQLException {
        Bairro b =  new Bairro();
        b.setIdBairro(rs.getInt("id_bairro"));
        b.setNomeBairro(rs.getString("nome_bairro"));
        b.setNomeCidade(rs.getString("nome_cidade"));
        b.setUf(rs.getString("uf"));
        return b;
    }

    public List<Bairro> listaBairros() {
        List<Bairro> bairros = new ArrayList<>();
        String select = "SELECT * FROM tb_bairro ORDER BY nome_bairro";
        try(Connection conexao = new ConnectionFactory().obterConexao();
            PreparedStatement stmt = conexao.prepareStatement(select))
        {
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                bairros.add(mapear(rs));
            }
        }catch(SQLException e){
            throw new RuntimeException(e);
        }
        return bairros;
    }

    public Bairro buscarBairro(int id) {
        String select = "SELECT * FROM tb_bairro WHERE id_bairro=?";
        try(Connection conexao = new ConnectionFactory().obterConexao();
            PreparedStatement stmt = conexao.prepareStatement(select))
        {
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            if(rs.next()){
                return mapear(rs);
            }
        }catch(SQLException e){
            throw new RuntimeException(e);
        }
        return null;
    }
}
