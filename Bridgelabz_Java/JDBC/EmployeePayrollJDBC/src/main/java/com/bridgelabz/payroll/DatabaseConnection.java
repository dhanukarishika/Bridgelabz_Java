
package com.bridgelabz.payroll;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {

    private static final String URL =
            "jdbc:mysql://localhost:3306/payroll_service";

    public static Connection getConnection()
            throws SQLException {

        String username = System.getenv("DB_USER");
        String password = System.getenv("DB_PASSWORD");

        if (username == null || password == null) {
            throw new IllegalStateException(
                    "Set DB_USER and DB_PASSWORD environment variables"
            );
        }

        return DriverManager.getConnection(
                URL, username, password);
    }

    public static void main(String[] args) {

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            try (Connection connection = getConnection()) {
                System.out.println(
                        "MySQL Connection Established Successfully!");
            }

        } catch (ClassNotFoundException e) {
            System.out.println(
                    "MySQL JDBC Driver Not Found: " + e.getMessage());

        } catch (SQLException | IllegalStateException e) {
            System.out.println(
                    "Database Connection Failed: " + e.getMessage());
        }
    }
}
