package com.coopcredit.domain.model.user;

import java.util.concurrent.atomic.AtomicLong;

/**
 * Value Object for unique User identifiers.
 */
public record UserId(Long value) {



    private static final AtomicLong SEQUENCE = new AtomicLong(1);

    public static UserId generate() {
        return new UserId(SEQUENCE.getAndIncrement());
    }
}
