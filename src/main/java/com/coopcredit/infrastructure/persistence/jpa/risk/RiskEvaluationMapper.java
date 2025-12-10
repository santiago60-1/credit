package com.coopcredit.infrastructure.persistence.jpa.risk;

import com.coopcredit.domain.model.risk.RiskEvaluation;
import com.coopcredit.domain.model.risk.RiskLevel;
import org.springframework.stereotype.Component;

import java.time.OffsetDateTime;

@Component
public class RiskEvaluationMapper {

    // De dominio a entidad
    public RiskEvaluationEntity toEntity(RiskEvaluation evaluation) {
        if (evaluation == null) return null;

        RiskEvaluationEntity entity = new RiskEvaluationEntity();
        entity.setId(evaluation.getId() != null ? evaluation.getId().toString() : null);
        entity.setScore(evaluation.getScore());
        entity.setNivelRiesgo(evaluation.getRiskLevel());
        entity.setDetalle(evaluation.getDetail());
        return entity;
    }

    // De entidad a dominio
    public RiskEvaluation toDomain(RiskEvaluationEntity entity) {
        if (entity == null) return null;

        return new RiskEvaluation(
                entity.getId(),
                entity.getScore(),
                entity.getNivelRiesgo() != null ? entity.getNivelRiesgo() : RiskLevel.MEDIO,
                entity.getDetalle(),
                OffsetDateTime.now()
        );
    }
}
