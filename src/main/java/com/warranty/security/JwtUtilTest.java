
package com.warranty.security;

import com.warranty.model.User;
import com.warranty.service.AuthService;
import io.jsonwebtoken.Claims;

/**
 * Tests JWT generation and validation.
 */
public class JwtUtilTest {

    public static void main(String[] args) {

        try {
            // Authenticate the existing test customer.
            AuthService authService = new AuthService();

            User user = authService.loginUser(
                    "testcustomer01@example.com",
                    "TestPassword@123"
            );

            if (user == null) {
                System.out.println("Login failed. Cannot generate JWT.");
                return;
            }

            // Generate a token for the authenticated user.
            String token = JwtUtil.generateToken(user);

            // Validate the generated token.
            boolean valid = JwtUtil.isTokenValid(token);

            // Read the claims from the token.
            Claims claims = JwtUtil.extractClaims(token);

            System.out.println("JWT generated successfully!");
            System.out.println("Token: " + token);
            System.out.println("Token valid: " + valid);
            System.out.println("User ID: " + claims.getSubject());
            System.out.println("Email: " + claims.get("email"));
            System.out.println("Role: " + claims.get("role"));

        } catch (Exception exception) {
            System.err.println("JWT test failed: " + exception.getMessage());
            exception.printStackTrace();
        }
    }
}
