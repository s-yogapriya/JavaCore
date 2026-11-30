package com.warranty;

import com.warranty.dao.DatabaseConnection;

import java.sql.Connection;
import java.sql.SQLException;

/**
 * Tests connectivity between WarrantyConnect and SQL Server.
 */
public class DatabaseConnectionTest {

    public static void main(String[] args) {

        // Attempt to establish a database connection.
        try (Connection connection =
                     DatabaseConnection.getConnection()) {

            // Display connection details after successful connection.
            System.out.println("Connected to SQL Server successfully!");
            System.out.println("Database: "
                    + connection.getCatalog());
            System.out.println("Connection Status: "
                    + !connection.isClosed());

        } catch (SQLException exception) {

            // Display database connection errors.
            System.err.println("Database connection failed!");
            exception.printStackTrace();
        }
    }
}
