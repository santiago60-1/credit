package com.coopcredit.domain.model.loan;

import com.coopcredit.domain.model.member.Member;
import com.coopcredit.domain.model.risk.RiskEvaluation;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.Objects;
import java.util.Optional;

/**
 * Domain model representing a loan (credit) request.
 *
 * Design notes:
 * - Single Responsibility: this class stores request data and a few immediate domain behaviors
 *   (installment calculation and attaching a risk evaluation).
 * - This class intentionally does not implement persistence or validation concerns that belong
 *   to application/adapters (e.g. uniqueness checks).
 * - Methods preserve invariants and throw IllegalStateException or IllegalArgumentException when violated.
 */
public class LoanRequest {
    private final Long id; // domain id may be null until persisted; adapters will assign database id
    private final Member requester;         // associated Member domain object (aggregate reference)
    private BigDecimal loanAmount;          // requested amount
    private int termMonths;                 // term in months
    private BigDecimal annualInterestRate;  // annual interest rate as percentage (e.g., 12.5 means 12.5% APR)
    private final LocalDateTime createdAt;
    private LoanRequestStatus status;
    private RiskEvaluation evaluation;     // evaluation attached after processing (nullable until evaluated)
    private String rejectionReason;        // if rejected, domain stores a reason

    /**
     * Construct a new LoanRequest (initially PENDING).
     *
     * @param id                 optional id (can be null until persisted)
     * @param requester          Member who requests the loan (not null)
     * @param loanAmount         requested amount (must be > 0)
     * @param termMonths         term in months (must be > 0)
     * @param annualInterestRate annual interest rate as percentage (must be >= 0)
     * @param createdAt          request timestamp (not null)
     */
    public LoanRequest(Long id,
                       Member requester,
                       BigDecimal loanAmount,
                       int termMonths,
                       BigDecimal annualInterestRate,
                       LocalDateTime createdAt) {
        Objects.requireNonNull(requester, "requester must not be null");
        validateLoanAmount(loanAmount);
        validateTermMonths(termMonths);
        validateInterestRate(annualInterestRate);
        Objects.requireNonNull(createdAt, "createdAt must not be null");

        this.id = id;
        this.requester = requester;
        this.loanAmount = loanAmount;
        this.termMonths = termMonths;
        this.annualInterestRate = annualInterestRate;
        this.createdAt = createdAt;
        this.status = LoanRequestStatus.PENDING;
    }

    private void validateLoanAmount(BigDecimal amount) {
        if (amount == null) {
            throw new IllegalArgumentException("loanAmount must not be null");
        }
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("loanAmount must be greater than zero");
        }
    }

    private void validateTermMonths(int months) {
        if (months <= 0) {
            throw new IllegalArgumentException("termMonths must be greater than zero");
        }
    }

    private void validateInterestRate(BigDecimal rate) {
        if (rate == null) {
            throw new IllegalArgumentException("annualInterestRate must not be null");
        }
        if (rate.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("annualInterestRate must be non-negative");
        }
    }

    // ------ Domain behavior ------

    /**
     * Calculates the monthly installment using the standard annuity formula:
     *   payment = P * r / (1 - (1 + r)^-n)
     * where r is the monthly rate (decimal), n is termMonths, P is loanAmount.
     *
     * Interest: annualInterestRate is percentage (e.g. 12.0 => 12% per year).
     *
     * @return monthly installment rounded to 2 decimal places (HALF_EVEN)
     */
    public BigDecimal calculateMonthlyInstallment() {
        // Convert annual percentage to monthly decimal rate
        BigDecimal monthlyRate = annualInterestRate.divide(BigDecimal.valueOf(100), 10, RoundingMode.HALF_EVEN)
                .divide(BigDecimal.valueOf(12), 10, RoundingMode.HALF_EVEN);

        if (monthlyRate.compareTo(BigDecimal.ZERO) == 0) {
            // zero interest -> simple division
            return loanAmount.divide(BigDecimal.valueOf(termMonths), 2, RoundingMode.HALF_EVEN);
        }

        // Using formula: payment = P * r / (1 - (1 + r)^-n)
        BigDecimal onePlusR = BigDecimal.ONE.add(monthlyRate);
        // pow with BigDecimal: use double for exponent but keep precision for calculation
        double denominatorPow = Math.pow(onePlusR.doubleValue(), -termMonths);
        BigDecimal denominator = BigDecimal.ONE.subtract(BigDecimal.valueOf(denominatorPow));

        BigDecimal numerator = loanAmount.multiply(monthlyRate);
        BigDecimal payment = numerator.divide(denominator, 10, RoundingMode.HALF_EVEN);

        return payment.setScale(2, RoundingMode.HALF_EVEN);
    }

    /**
     * Attach a RiskEvaluation produced by the risk service and update status accordingly.
     * This method enforces that evaluation can be attached only once.
     *
     * Business rule:
     * - The application service is responsible for applying approval/rejection policies.
     * - This domain object stores the final decision and rejection reason if any.
     *
     * @param evaluation the risk evaluation (not null)
     * @param approved   whether the decision is approved
     * @param reason     optional rejection reason (required if approved == false)
     */
    public void attachEvaluation(RiskEvaluation evaluation, boolean approved, String reason) {
        Objects.requireNonNull(evaluation, "evaluation must not be null");
        if (this.evaluation != null) {
            throw new IllegalStateException("LoanRequest already evaluated");
        }
        if (!approved && (reason == null || reason.trim().isEmpty())) {
            throw new IllegalArgumentException("rejection reason must be provided when not approved");
        }

        this.evaluation = evaluation;
        if (approved) {
            this.status = LoanRequestStatus.APPROVED;
            this.rejectionReason = null;
        } else {
            this.status = LoanRequestStatus.REJECTED;
            this.rejectionReason = reason;
        }
    }

    /**
     * Utility: returns the monthly installment as Optional (present after construction).
     */
    public Optional<BigDecimal> getMonthlyInstallment() {
        return Optional.ofNullable(calculateMonthlyInstallment());
    }

    // ------ Getters / limited setters ------

    public Long getId() {
        return id;
    }

    public Member getRequester() {
        return requester;
    }

    public BigDecimal getLoanAmount() {
        return loanAmount;
    }

    public int getTermMonths() {
        return termMonths;
    }

    public BigDecimal getAnnualInterestRate() {
        return annualInterestRate;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LoanRequestStatus getStatus() {
        return status;
    }

    public RiskEvaluation getEvaluation() {
        return evaluation;
    }

    public String getRejectionReason() {
        return rejectionReason;
    }

    // Setter-like update methods (mutating domain model in a controlled way)

    /**
     * Update amount, term and interest rate before evaluation. Allowed only if request is still PENDING.
     *
     * @param amount new amount (> 0)
     * @param termMonths new term (> 0)
     * @param annualInterestRate new rate (>= 0)
     */
    public void updateRequest(BigDecimal amount, int termMonths, BigDecimal annualInterestRate) {
        if (this.status != LoanRequestStatus.PENDING) {
            throw new IllegalStateException("Only pending requests can be updated");
        }
        validateLoanAmount(amount);
        validateTermMonths(termMonths);
        validateInterestRate(annualInterestRate);

        this.loanAmount = amount;
        this.termMonths = termMonths;
        this.annualInterestRate = annualInterestRate;
    }

    /**
     * Approve this loan request. Allowed only when status is PENDING.
     */
    public void approve() {
        if (this.status != LoanRequestStatus.PENDING) {
            throw new IllegalStateException("Only pending requests can be approved");
        }
        this.status = LoanRequestStatus.APPROVED;
        this.rejectionReason = null;
    }

    /**
     * Reject this loan request with a reason. Allowed only when status is PENDING.
     */
    public void reject(String reason) {
        if (reason == null || reason.trim().isEmpty()) {
            throw new IllegalArgumentException("rejection reason must be provided");
        }
        if (this.status != LoanRequestStatus.PENDING) {
            throw new IllegalStateException("Only pending requests can be rejected");
        }
        this.status = LoanRequestStatus.REJECTED;
        this.rejectionReason = reason;
    }

    /**
     * Update status directly (used during reconstruction from persistence).
     */
    public void updateStatus(LoanRequestStatus newStatus) {
        if (newStatus == null) {
            throw new IllegalArgumentException("status must not be null");
        }
        this.status = newStatus;
    }

    /**
     * Attach risk evaluation to this request.
     */
    public void attachEvaluation(RiskEvaluation evaluation) {
        this.evaluation = evaluation;
    }

    // equals / hashCode based on id if present, otherwise on requester + createdAt

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        LoanRequest that = (LoanRequest) o;
        if (this.id != null && that.id != null) {
            return this.id.equals(that.id);
        }
        // fallback identity: requester + createdAt
        return requester.equals(that.requester) && createdAt.equals(that.createdAt);
    }

    @Override
    public int hashCode() {
        if (id != null) {
            return Objects.hash(id);
        }
        return Objects.hash(requester, createdAt);
    }
}
