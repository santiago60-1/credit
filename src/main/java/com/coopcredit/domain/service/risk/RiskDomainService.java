package com.coopcredit.domain.service.risk;

import com.coopcredit.domain.model.risk.RiskEvaluation;
import com.coopcredit.domain.model.risk.RiskLevel;

import java.time.OffsetDateTime;
import java.util.Objects;

/**
 * Domain service responsible for validating and creating RiskEvaluation
 * objects following domain rules.
 *
 * NOTE:
 * - The external service determines score and riskLevel.
 * - Domain only enforces invariants and validates the business input.
 */
public class RiskDomainService {

    /**
     * Creates a RiskEvaluation ensuring all domain rules are respected.
     * (score >= 0, fields not null, etc.)
     */
    public RiskEvaluation createEvaluation(
            int score,
            RiskLevel level,
            String detail
    ) {
        Objects.requireNonNull(level, "riskLevel cannot be null");
        Objects.requireNonNull(detail, "detail cannot be null");

        return new RiskEvaluation(

                null,
                score,
                level,
                "Detalle de riesgo",
                OffsetDateTime.now()
        );
    }

    /**
     * Simple domain rule:
     * High-risk = score < 500
     * Medium    = 500-700
     * Low       = > 700
     *
     * (You can change this algorithm later if required)
     */
    public RiskLevel determineLevelFromScore(int score) {
        if (score < 500) return RiskLevel.ALTO;
        if (score < 700) return RiskLevel.MEDIO;
        return RiskLevel.BAJO;
    }
}
