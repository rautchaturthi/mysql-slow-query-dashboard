package com.slowquery.connection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public final class DBConnection {
    private static final String URL = System.getenv().getOrDefault(
            "DB_URL",
            "jdbc:mysql://localhost:3306/performance_schema?serverTimezone=UTC"
    );
    private static final String USER = System.getenv().getOrDefault("DB_USER", "root");

    private DBConnection() { }

    public static Connection getConnection() throws SQLException {
        String password = System.getenv("crrp");
        if (password == null || password.isBlank()) {
            throw new SQLException("DB_PASSWORD is not set in the application environment.");
        }
        return DriverManager.getConnection(URL, USER, password);
    }
}
