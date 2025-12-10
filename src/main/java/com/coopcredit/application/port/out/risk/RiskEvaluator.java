package com.coopcredit.application.port.out.risk;

import com.coopcredit.domain.model.risk.RiskEvaluation;
import java.math.BigDecimal;

public interface RiskEvaluator {
    RiskEvaluation evaluateRisk(String documento, BigDecimal monto, int plazo);
}
