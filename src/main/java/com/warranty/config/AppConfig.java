
package com.warranty.config;

import io.github.cdimascio.dotenv.Dotenv;

/**
 * Centralizes application configuration.
 */
public final class AppConfig {

    // Load the .env file from the project root.
    private static final Dotenv DOTENV =
            Dotenv.configure()
                    .ignoreIfMissing()
                    .load();

    // Read the JWT secret, preferring the system environment variable.
    private static final String JWT_SECRET = getValue(
            "WARRANTYCONNECT_JWT_SECRET"
    );

    // Prevent object creation.
    private AppConfig() {
    }

    /**
     * Reads a configuration value from the environment or .env file.
     */
    private static String getValue(String key) {

        // System environment variables take priority over .env values.
        String value = System.getenv(key);

        if (value == null || value.isBlank()) {
            value = DOTENV.get(key);
        }

        if (value == null || value.isBlank()) {
            throw new IllegalStateException(
                    "Missing configuration: " + key
            );
        }

        return value.trim();
    }

    /**
     * Returns the configured JWT secret.
     */
    public static String getJwtSecret() {
        return JWT_SECRET;
    }
}
