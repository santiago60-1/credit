package com.coopcredit.domain.service.user;

import com.coopcredit.domain.model.user.*;

/**
 * Domain service containing business rules for User creation and management.
 */
public class UserDomainService {

    public void validateCredentials(Credentials credentials) {
        if (credentials == null) {
            throw new IllegalArgumentException("Credentials cannot be null.");
        }
        if (credentials.username() == null || credentials.username().isBlank()) {
            throw new IllegalArgumentException("Username cannot be empty.");
        }
        if (credentials.rawPassword() == null || credentials.rawPassword().length() < 6) {
            throw new IllegalArgumentException("Password must contain at least 6 characters.");
        }
    }

    public User createUser(Credentials credentials, Role role) {
        validateCredentials(credentials);

        if (role == null) {
            throw new IllegalArgumentException("Role cannot be null.");
        }

        return new User(
                UserId.generate(),
                credentials,
                role,
                true // active on creation
        );
    }

    public void changeUserRole(User user, Role newRole) {
        if (user == null) {
            throw new IllegalArgumentException("User cannot be null.");
        }
        if (newRole == null) {
            throw new IllegalArgumentException("Role cannot be null.");
        }
        user.changeRole(newRole);
    }

    public void deactivateUser(User user) {
        if (user == null) {
            throw new IllegalArgumentException("User cannot be null.");
        }
        user.deactivate();
    }
}
