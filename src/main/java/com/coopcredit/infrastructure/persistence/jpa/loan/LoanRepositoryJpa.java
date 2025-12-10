package com.coopcredit.infrastructure.persistence.jpa.loan;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LoanRepositoryJpa extends JpaRepository<LoanRequestEntity, String> {
}
