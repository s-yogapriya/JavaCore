
package com.warranty.model;

/**
 * Represents a WarrantyConnect user.
 */
public class User {

    private long userId;
    private String fullName;
    private String email;
    private String passwordHash;
    private String role;

    // Creates a user object with database values.
    public User(
            long userId,
            String fullName,
            String email,
            String passwordHash,
            String role
    ) {
        this.userId = userId;
        this.fullName = fullName;
        this.email = email;
        this.passwordHash = passwordHash;
        this.role = role;
    }

    public long getUserId() {
        return userId;
    }

    public String getFullName() {
        return fullName;
    }

    public String getEmail() {
        return email;
    }

    public String getPasswordHash() {
        return passwordHash;
    }

    public String getRole() {
        return role;
    }
}
