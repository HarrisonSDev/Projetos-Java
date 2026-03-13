package charityforlife;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {

    private static final String DB_URL = "jdbc:mysql://localhost:3306/charity_db?useTimezone=true&serverTimezone=UTC";
    private static final String USER = "root"; // <-- Mude para seu usuário (ex: "root")
    private static final String PASS = ""; // <-- MUDE PARA SUA SENHA


    public static Connection getConnection() {
        Connection conn = null;
        try {
            // Tenta carregar o driver JDBC
            Class.forName("com.mysql.cj.jdbc.Driver");
            // Estabelece a conexão
            conn = DriverManager.getConnection(DB_URL, USER, PASS);
        } catch (ClassNotFoundException e) {
            System.err.println("Driver JDBC do MySQL não encontrado!");
            e.printStackTrace();
        } catch (SQLException e) {
            System.err.println("Erro ao conectar ao banco de dados:");
            e.printStackTrace();
        }
        return conn;
    }
}