package com.warranty.security;

/**
 * Tests password hashing and verification.
 */
public class PasswordUtilTest {

    public static void main(String[] args) {

        // Create a sample password and generate its BCrypt hash.
        String password = "TestPassword@123";
        String hashedPassword = PasswordUtil.hashPassword(password);

        // Verify the original password and an incorrect password.
        System.out.println("Hashed password: " + hashedPassword);
        System.out.println(
                "Correct password: "
                        + PasswordUtil.verifyPassword(password, hashedPassword)
        );
        System.out.println(
                "Incorrect password: "
                        + PasswordUtil.verifyPassword("WrongPassword", hashedPassword)
        );
    }
}
