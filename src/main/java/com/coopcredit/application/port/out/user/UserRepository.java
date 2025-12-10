package com.coopcredit.application.port.out.user;

import com.coopcredit.domain.model.user.User;
import com.coopcredit.domain.model.user.UserId;

import java.util.Optional;

/**
 * Domain Repository (pure domain contract).
 * Declares the operations that the User Aggregate needs.
 * The infrastructure layer will implement this interface.
 */
public interface UserRepository {

    Optional<User> findById(UserId id);

    Optional<User> findByUsername(String username);

    void save(User user);
}