package org.example.budgetbuddy.config;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import static org.example.budgetbuddy.utils.ApplicationPropertiesUtils.getProperty;

public class DatasourceConfig {
    public static Connection getConnection() throws SQLException {
        Connection conn;
        try {
             String url = getProperty("datasource.url");
             String username = getProperty("datasource.username");
             String password = getProperty("datasource.password");

            // Establish the connection
            conn = DriverManager.getConnection(url, username, password);
            System.out.println("Database connected successfully!");
        } catch (SQLException e) {
            System.err.println("Connection failed!");
            throw new RuntimeException(e);
        }

        return conn;
    }

    public static void closeConnection(Connection conn) {
        if (conn != null) {
            try {
                conn.close();
                System.out.println("Connection closed.");
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}
