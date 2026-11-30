package com.warranty.service;

import com.warranty.dao.UserDAO;
import com.warranty.security.PasswordUtil;

import java.sql.SQLException;
import java.util.Locale;

import com.warranty.model.User;

/**
 * Handles authentication-related business logic.
 */
public class AuthService {

    // Reuse the DAO for all user database operations.
    private final UserDAO userDAO;

    /**
     * Initializes the service with its database access object.
     */
    public AuthService() {
        this.userDAO = new UserDAO();
    }

    /**
     * Registers a new user after validating and hashing the password.
     *
     * @param fullName user's full name
     * @param email user's email address
     * @param password plain-text password entered during registration
     * @param role CUSTOMER or SHOP
     * @return true if registration succeeds
     * @throws IllegalArgumentException if the supplied data is invalid
     * @throws SQLException if the database operation fails
     */
    public boolean registerUser(
            String fullName,
            String email,
            String password,
            String role
    ) throws SQLException {

        // Validate required registration fields.
        if (fullName == null || fullName.isBlank()
                || email == null || email.isBlank()
                || password == null || password.isBlank()
                || role == null || role.isBlank()) {
            throw new IllegalArgumentException(
                    "All registration fields are required."
            );
        }

        // Normalize values before validation and database storage.
        fullName = fullName.trim();
        email = email.trim().toLowerCase(Locale.ROOT);
        role = role.trim().toUpperCase(Locale.ROOT);

        // Validate email format.
        if (!email.matches("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$")) {
            throw new IllegalArgumentException("Invalid email address.");
        }

        // Enforce a minimum password length.
        if (password.length() < 8) {
            throw new IllegalArgumentException(
                    "Password must contain at least 8 characters."
            );
        }

        // Allow only the two application roles.
        if (!role.equals("CUSTOMER") && !role.equals("SHOP")) {
            throw new IllegalArgumentException("Invalid user role.");
        }

        // Hash the password before sending it to the database.
        String passwordHash = PasswordUtil.hashPassword(password);

        // Save the new user using the reusable DAO.
        return userDAO.saveUser(fullName, email, passwordHash, role);
    }

    /**
     * Authenticates a user using their email and password.
     *
     * @return User object if credentials are valid; otherwise null
     */
    public User loginUser(String email, String password) throws SQLException {

        // Reject missing login details.
        if (email == null || email.isBlank()
                || password == null || password.isBlank()) {
            return null;
        }

        // Normalize the email before database lookup.
        email = email.trim().toLowerCase(Locale.ROOT);

        // Retrieve the registered user.
        User user = userDAO.findByEmail(email);

        // Reject unknown users or incorrect passwords.
        if (user == null
                || !PasswordUtil.verifyPassword(
                password,
                user.getPasswordHash()
        )) {
            return null;
        }

        // Return the authenticated user.
        return user;
    }
}
