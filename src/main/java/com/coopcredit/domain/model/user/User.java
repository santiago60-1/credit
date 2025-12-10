package com.coopcredit.domain.model.user;

/**
 * User aggregate root.
 * Represents an authenticated system user.
 */
public class User {

    private final UserId id;
    private Credentials credentials;
    private Role role;
    private boolean active;

    public User(UserId id, Credentials credentials, Role role, boolean active) {
        this.id = id;
        this.credentials = credentials;
        this.role = role;
        this.active = active;
    }

    public UserId getId() { return id; }

    public Credentials getCredentials() { return credentials; }

    public Role getRole() { return role; }

    public boolean isActive() { return active; }

    public void changePassword(String newPassword) {
        this.credentials = credentials.withNewPassword(newPassword);
    }

    public void changeRole(Role newRole) {
        this.role = newRole;
    }

    public void deactivate() {
        this.active = false;
    }
}
