
package com.canteen.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    private static final String URL =
            System.getenv("DB_URL");

    private static final String USER =
            System.getenv("DB_USER");

    private static final String PASSWORD =
            System.getenv("DB_PASSWORD");

    public static Connection getConnection() throws SQLException {

        if (URL == null || USER == null || PASSWORD == null) {
            throw new SQLException(
                "Database configuration is missing. Set DB_URL, DB_USER and DB_PASSWORD."
            );
        }

        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    public static void main(String[] args) {

        try (Connection connection = getConnection()) {

            System.out.println("SMART CANTEEN DATABASE CONNECTED!");
            System.out.println("Database: " + connection.getCatalog());
            System.out.println("Connection successful!");

        } catch (SQLException e) {

            System.out.println("Database connection failed!");
            System.out.println("Reason: " + e.getMessage());
        }
    }
}
