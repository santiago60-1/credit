package com.coopcredit.infrastructure.adapters.risk;

import com.coopcredit.application.port.out.risk.RiskEvaluator;
import com.coopcredit.domain.model.risk.RiskEvaluation;
import com.coopcredit.domain.model.risk.RiskLevel;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.Random;

@Service
public class RiskEvaluatorAdapter implements RiskEvaluator {

    @Override
    public RiskEvaluation evaluateRisk(String documento, BigDecimal monto, int plazo) {
        int seed = Math.abs(documento.hashCode()) % 1000;
        Random random = new Random(seed);
        int score = 300 + random.nextInt(651); // 300-950
        RiskLevel nivel;
        String detalle;
        if(score <= 500) { nivel = RiskLevel.ALTO; detalle = "Historial crediticio alto riesgo"; }
        else if(score <= 700) { nivel = RiskLevel.MEDIO; detalle = "Historial crediticio moderado"; }
        else { nivel = RiskLevel.BAJO; detalle = "Historial crediticio bajo riesgo"; }

        // Use correct RiskEvaluation constructor: (score, riskLevel, detail, evaluatedAt)
        return new RiskEvaluation(
                null,
                score,
                nivel,
                detalle,
                OffsetDateTime.now()
        );
    }
}