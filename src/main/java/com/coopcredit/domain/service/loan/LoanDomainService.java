package com.coopcredit.domain.service.loan;

import com.coopcredit.domain.model.loan.LoanRequest;
import com.coopcredit.domain.model.loan.LoanRequestStatus;
import com.coopcredit.domain.model.member.Member;
import com.coopcredit.domain.model.risk.RiskEvaluation;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Objects;

/**
 * Domain service for LoanRequest business rules.
 *
 * - Creates loan requests in a valid domain state.
 * - Validates rules before updating a request.
 * - Applies risk evaluations (result produced outside domain).
 */
public class LoanDomainService {

    /**
     * Creates a new LoanRequest applying domain rules.
     */
    public LoanRequest createLoanRequest(
            Member requester,
            BigDecimal amount,
            int termMonths,
            BigDecimal annualRate
    ) {
        Objects.requireNonNull(requester, "requester cannot be null");
        Objects.requireNonNull(amount, "amount cannot be null");
        Objects.requireNonNull(annualRate, "annualRate cannot be null");

        return new LoanRequest(
                null, // domain does NOT assign ids
                requester,
                amount,
                termMonths,
                annualRate,
                LocalDateTime.now()
        );
    }

    /**
     * Updates the loan request.
     * Domain ensures only PENDING requests can be updated.
     */
    public void updateRequest(
            LoanRequest loan,
            BigDecimal newAmount,
            int newTerm,
            BigDecimal newRate
    ) {
        Objects.requireNonNull(loan, "loan cannot be null");
        loan.updateRequest(newAmount, newTerm, newRate);
    }

    /**
     * Applies a risk evaluation to the loan request.
     * Domain enforces:
     * - evaluation can only be applied once
     * - if not approved → must include reason
     */
    public void applyRiskEvaluation(
            LoanRequest loan,
            RiskEvaluation evaluation,
            boolean approved,
            String rejectionReason
    ) {
        Objects.requireNonNull(loan, "loan cannot be null");
        Objects.requireNonNull(evaluation, "evaluation cannot be null");

        loan.attachEvaluation(evaluation, approved, rejectionReason);
    }

    /**
     * Calculate the monthly installment using the domain method.
     */
    public BigDecimal calculateInstallment(LoanRequest loan) {
        Objects.requireNonNull(loan, "loan cannot be null");
        return loan.calculateMonthlyInstallment();
    }

    /**
     * Verifies if a loan is still pending.
     */
    public boolean isPending(LoanRequest loan) {
        return loan.getStatus() == LoanRequestStatus.PENDING;
    }
}
