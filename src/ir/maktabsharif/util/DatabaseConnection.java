package ir.maktabsharif.util;

import ir.maktabsharif.exception.DatabaseConnectionException;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {
    private static final String URL = "jdbc:postgresql://localhost:5432/warehouse";
    private static final String USERNAME = "postgres";
    private static final String PASSWORD = "Nima.s.1";

    public static Connection getConnectio() {
        try {
            Connection connection = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            return connection;
        } catch (SQLException e) {
            throw new DatabaseConnectionException("connection failed ! " + e.getMessage());
        }
    }
}
