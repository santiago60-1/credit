package com.coopcredit.domain.model.risk;

import java.time.OffsetDateTime;
import java.util.Objects;

/**
 * Immutable value object representing a risk evaluation result.
 *
 * Design notes:
 * - Immutable: once created it cannot be changed (safer for concurrency and reasoning).
 * - This object is created by application/adapters after receiving the response from Risk service.
 */
public final class RiskEvaluation {

    private String id;
    private final int score;               // e.g., 300..950
    private final RiskLevel riskLevel;     // ALTO / MEDIO / BAJO
    private final String detail;           // human readable detail
    private final OffsetDateTime evaluatedAt;

    public RiskEvaluation(String id,int score, RiskLevel riskLevel, String detail, OffsetDateTime evaluatedAt) {
        if (score < 0) throw new IllegalArgumentException("score must be non-negative");
        Objects.requireNonNull(riskLevel, "riskLevel must not be null");
        Objects.requireNonNull(detail, "detail must not be null");



        this.id=id;
        this.score = score;
        this.riskLevel = riskLevel;
        this.detail = detail;
        this.evaluatedAt = evaluatedAt;
    }

    public String getId() {
        return id;
    }

    public int getScore() {
        return score;
    }

    public RiskLevel getRiskLevel() {
        return riskLevel;
    }

    public String getDetail() {
        return detail;
    }

    public OffsetDateTime getEvaluatedAt() {
        return evaluatedAt;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        RiskEvaluation that = (RiskEvaluation) o;
        return score == that.score && riskLevel == that.riskLevel && evaluatedAt.equals(that.evaluatedAt);
    }

    @Override
    public int hashCode() {
        return Objects.hash(score, riskLevel, evaluatedAt);
    }
}
