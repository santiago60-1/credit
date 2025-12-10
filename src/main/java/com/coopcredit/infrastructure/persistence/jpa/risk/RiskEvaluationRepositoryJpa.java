package com.coopcredit.infrastructure.persistence.jpa.risk;

import org.springframework.data.jpa.repository.JpaRepository;

public interface RiskEvaluationRepositoryJpa extends JpaRepository<RiskEvaluationEntity, String> {
    // Repositorio simple, solo CRUD
}
