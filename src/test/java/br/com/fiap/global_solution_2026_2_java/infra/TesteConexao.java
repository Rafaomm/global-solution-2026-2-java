package br.com.fiap.global_solution_2026_2_java.infra;


import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import javax.sql.DataSource;
import java.sql.Connection;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
public class TesteConexao {

    @Autowired
    private DataSource dataSource;

    @Test
    void deveConectarNoBanco() throws Exception {
        try (Connection conn = dataSource.getConnection()) {
            assertTrue(conn.isValid(2)); // timeout de 2 segundos
        }
    }
}
