import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexao {
    private static final String URL =
        "jdbc:postgresql://projetos.farroupilha.ifrs.edu.br:35015/aluno11";
    private static final String USUARIO = "aluno11";
    private static final String SENHA = "Lu20441404@#";

    public static Connection conectar() throws SQLException {
        return DriverManager.getConnection(URL, USUARIO, SENHA);
    }
}
