
package com.warranty.service;

import com.warranty.model.User;
import java.sql.SQLException;

/**
 * Tests user login authentication.
 */
public class AuthServiceLoginTest {

    public static void main(String[] args) {

        AuthService authService = new AuthService();

        try {
            // Test with the account registered earlier.
            User user = authService.loginUser(
                    "testcustomer01@example.com",
                    "TestPassword@123"
            );

            if (user != null) {
                System.out.println("Login successful!");
                System.out.println("Welcome: " + user.getFullName());
                System.out.println("Role: " + user.getRole());
            } else {
                System.out.println("Invalid email or password.");
            }

        } catch (SQLException exception) {
            System.err.println("Database error: " + exception.getMessage());
        }
    }
}
