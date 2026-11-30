
package com.warranty.security;

import com.warranty.config.AppConfig;
import com.warranty.model.User;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;

import javax.crypto.SecretKey;
import java.util.Date;

/**
 * Generates and validates JSON Web Tokens.
 */
public final class JwtUtil {

    // JWT tokens expire after one hour.
    private static final long TOKEN_EXPIRATION = 60 * 60 * 1000;

    // Create the signing key using the configured Base64 secret.
    private static final SecretKey SIGNING_KEY = Keys.hmacShaKeyFor(
            Decoders.BASE64.decode(AppConfig.getJwtSecret())
    );

    // Prevent object creation.
    private JwtUtil() {
    }

    /**
     * Generates a JWT for an authenticated user.
     */
    public static String generateToken(User user) {

        // Calculate token creation and expiration times.
        Date now = new Date();
        Date expiration = new Date(now.getTime() + TOKEN_EXPIRATION);

        // Create and digitally sign the JWT.
        return Jwts.builder()
                .subject(String.valueOf(user.getUserId()))
                .claim("role", user.getRole())
                .claim("email", user.getEmail())
                .issuedAt(now)
                .expiration(expiration)
                .signWith(SIGNING_KEY)
                .compact();
    }

    /**
     * Checks the JWT signature and expiration.
     */
    public static boolean isTokenValid(String token) {

        try {
            // Parse the signed token to validate it.
            Jwts.parser()
                    .verifyWith(SIGNING_KEY)
                    .build()
                    .parseSignedClaims(token);

            return true;

        } catch (JwtException | IllegalArgumentException exception) {
            return false;
        }
    }

    /**
     * Extracts claims from a valid JWT.
     */
    public static Claims extractClaims(String token) {

        // Verify the signature before reading the token claims.
        return Jwts.parser()
                .verifyWith(SIGNING_KEY)
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }
}
