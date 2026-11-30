package com.warranty.service;

import java.sql.SQLException;

/**
 * Tests user registration through AuthService.
 */
public class AuthServiceTest {

    public static void main(String[] args) {

        // Create the authentication service.
        AuthService authService = new AuthService();

        try {
            // Register a sample customer.
            boolean registered = authService.registerUser(
                    "Test Customer",
                    "testcustomer01@example.com",
                    "TestPassword@123",
                    "CUSTOMER"
            );

            // Display the registration result.
            System.out.println(
                    registered
                            ? "User registered successfully!"
                            : "User registration failed."
            );

        } catch (IllegalArgumentException exception) {
            // Display validation errors.
            System.err.println("Validation error: " + exception.getMessage());

        } catch (SQLException exception) {
            // Display database errors, including duplicate email errors.
            System.err.println("Database error: " + exception.getMessage());
        }
    }
}
