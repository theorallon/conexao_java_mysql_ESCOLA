import java.sql.Connection;
import java.sql.DriverManager;

public class ConexaoBanco {
    private static final String URL = "jdbc:mysql://localhost:3306/escola?useSSL=false&serverTimezone=UTC";
    private static final String USUARIO = "root";
    private static final String SENHA = "";

    public static Connection conectar() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection conexao = DriverManager.getConnection(URL, USUARIO, SENHA);
            System.out.println("Conexao realizada!");
            return conexao;
        } catch (ClassNotFoundException erro) {
            System.out.println("Driver JDBC do MySQL nao encontrado!");
            System.out.println(erro.getMessage());
            return null;
        } catch (Exception erro) {
            System.out.println("Erro na conexao!");
            System.out.println(erro.getMessage());
            return null;
        }
    }
}
