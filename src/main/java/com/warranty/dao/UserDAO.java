
package com.warranty.dao;

import com.warranty.model.User;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * Handles database operations related to users.
 */
public class UserDAO {

    // SQL query for registering a new user.
    private static final String INSERT_USER_SQL =
            "INSERT INTO wc.Users (FullName, Email, PasswordHash, Role) "
                    + "VALUES (?, ?, ?, ?)";

    // SQL query for finding a user by email.
    private static final String FIND_USER_BY_EMAIL_SQL =
            "SELECT UserId, FullName, Email, PasswordHash, Role "
                    + "FROM wc.Users WHERE Email = ?";

    /**
     * Saves a new user in the database.
     */
    public boolean saveUser(
            String fullName,
            String email,
            String passwordHash,
            String role
    ) throws SQLException {

        // Reuse the centralized database connection.
        try (
                Connection connection = DatabaseConnection.getConnection();
                PreparedStatement statement =
                        connection.prepareStatement(INSERT_USER_SQL)
        ) {
            // Bind values safely to prevent SQL injection.
            statement.setString(1, fullName);
            statement.setString(2, email);
            statement.setString(3, passwordHash);
            statement.setString(4, role);

            // Return true when exactly one row is inserted.
            return statement.executeUpdate() == 1;
        }
    }

    /**
     * Finds a user using their email address.
     *
     * @param email user's registered email
     * @return User object, or null if no user exists
     */
    public User findByEmail(String email) throws SQLException {

        // Execute the lookup using a parameterized query.
        try (
                Connection connection = DatabaseConnection.getConnection();
                PreparedStatement statement =
                        connection.prepareStatement(FIND_USER_BY_EMAIL_SQL)
        ) {
            statement.setString(1, email);

            // Read the matching user record.
            try (ResultSet resultSet = statement.executeQuery()) {

                if (resultSet.next()) {
                    return new User(
                            resultSet.getLong("UserId"),
                            resultSet.getString("FullName"),
                            resultSet.getString("Email"),
                            resultSet.getString("PasswordHash"),
                            resultSet.getString("Role")
                    );
                }
            }
        }

        // No matching email was found.
        return null;
    }
}
