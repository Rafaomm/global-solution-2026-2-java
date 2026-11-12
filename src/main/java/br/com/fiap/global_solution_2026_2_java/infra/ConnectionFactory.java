package br.com.fiap.global_solution_2026_2_java.infra;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionFactory {

    public Connection obterConexao(){
        String url = "jdbc:oracle:thin:@oracle.fiap.com.br:1521:ORCL";
        String login = "rm569313";
        String senha = "180106";
        Connection conexao = null;
        try{
            conexao = DriverManager.getConnection(url,login,senha);
            return conexao;
        }catch(SQLException e){
            throw new RuntimeException("Falha ao conectar no banco: " + e.getMessage(), e);
        }
    }
}
