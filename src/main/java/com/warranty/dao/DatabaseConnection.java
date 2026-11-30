package com.warranty.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Provides a reusable database connection to SQL Server.
 *
 * This class centralizes database connection details so that
 * other DAO classes can reuse the same connection method.
 */
public final class DatabaseConnection {

    // SQL Server IP address and port number.
    private static final String SERVER_IP = "192.168.1.15";
    private static final String SERVER_PORT = "1433";

    // Database used by the WarrantyConnect application.
    private static final String DATABASE_NAME = "TR01_Test";

    // JDBC connection URL for Microsoft SQL Server.
    private static final String URL =
            "jdbc:sqlserver://" + SERVER_IP + ":" + SERVER_PORT + ";"
                    + "databaseName=" + DATABASE_NAME + ";"
                    + "encrypt=true;"
                    + "trustServerCertificate=true;";

    // SQL Server authentication credentials.
    private static final String USERNAME = "sa";
    private static final String PASSWORD = "sql";

    /**
     * Prevents object creation because this class provides
     * only static database connection functionality.
     */
    private DatabaseConnection() {
    }

    /**
     * Establishes and returns a connection to SQL Server.
     *
     * @return active SQL Server database connection
     * @throws SQLException if the connection cannot be established
     */
    public static Connection getConnection() throws SQLException {
        try {
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            System.out.println("SQL Server JDBC driver loaded successfully.");
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }

        return DriverManager.getConnection(
                URL,
                USERNAME,
                PASSWORD
        );
    }
}
