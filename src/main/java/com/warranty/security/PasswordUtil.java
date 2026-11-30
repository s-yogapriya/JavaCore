package com.warranty.security;

import org.mindrot.jbcrypt.BCrypt;

/**
 * Provides password hashing and verification using BCrypt.
 */
public final class PasswordUtil {

    // BCrypt work factor; higher values increase hashing time.
    private static final int WORK_FACTOR = 12;

    // Prevent object creation because this class contains static methods.
    private PasswordUtil() {
    }

    /**
     * Hashes a plain-text password before database storage.
     *
     * @param plainPassword password entered by the user
     * @return BCrypt password hash
     */
    public static String hashPassword(String plainPassword) {

        // Generate a salted BCrypt hash.
        return BCrypt.hashpw(
                plainPassword,
                BCrypt.gensalt(WORK_FACTOR)
        );
    }

    /**
     * Checks whether a password matches its stored BCrypt hash.
     *
     * @param plainPassword password entered during login
     * @param hashedPassword hash retrieved from the database
     * @return true if the password matches
     */
    public static boolean verifyPassword(
            String plainPassword,
            String hashedPassword
    ) {

        // BCrypt extracts the salt and work factor from the stored hash.
        return BCrypt.checkpw(plainPassword, hashedPassword);
    }
}
