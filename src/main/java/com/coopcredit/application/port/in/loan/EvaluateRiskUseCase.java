package com.coopcredit.application.port.in.loan;

import com.coopcredit.domain.model.risk.RiskEvaluation;

public interface EvaluateRiskUseCase {
    RiskEvaluation evaluateRisk(String loanId);


}