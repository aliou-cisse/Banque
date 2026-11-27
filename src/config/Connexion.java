package config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Connexion {
    private static final String URL = "jdbc:mysql://localhost:3306/banque2?serverTimezone=UTC&useSSL=false";
    private static String username = "root";
    private static String password = "";

    public static Connection ouvrir() throws SQLException{
        return DriverManager.getConnection(URL, username, password);
    }
}
