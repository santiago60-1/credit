package com.coopcredit.domain.model.user;

/**
 * Value Object representing immutable user credentials.
 */
public final class Credentials {

    private final String username;
    private final String rawPassword;

    public Credentials(String username, String rawPassword) {
        if (username == null || username.isBlank()) {
            throw new IllegalArgumentException("Username cannot be null or empty");
        }
        if (rawPassword == null || rawPassword.isBlank()) {
            throw new IllegalArgumentException("Password cannot be null or empty");
        }

        this.username = username;
        this.rawPassword = rawPassword;
    }

    public String username() {
        return username;
    }

    public String rawPassword() {
        return rawPassword;
    }

    public Credentials withNewPassword(String newPassword) {
        return new Credentials(this.username, newPassword);
    }
}
