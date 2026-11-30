package dados;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexao {

    private static final String URL =
        "jdbc:postgresql://projetos.farroupilha.ifrs.edu.br:35015/aluno09";

    private static final String USUARIO = "aluno09";
    private static final String SENHA = "aluno09";

    public static Connection conectar() throws SQLException {
        if (SENHA == null || SENHA.isEmpty()) {
            throw new SQLException("Configure a variavel DB_PASSWORD antes de executar.");
        }
        return DriverManager.getConnection(URL, USUARIO, SENHA);
    }
}