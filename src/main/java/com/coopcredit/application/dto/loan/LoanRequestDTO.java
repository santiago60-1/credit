package com.coopcredit.application.dto.loan;

import java.math.BigDecimal;

public class LoanRequestDTO {
    private String memberId;
    private BigDecimal amount;
    private int termMonths;        // opcional, puede tener valor por defecto
    private BigDecimal annualRate; // opcional, puede tener valor por defecto

    public String getMemberId() { return memberId; }
    public void setMemberId(String memberId) { this.memberId = memberId; }

    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }

    public int getTermMonths() { return termMonths; }
    public void setTermMonths(int termMonths) { this.termMonths = termMonths; }

    public BigDecimal getAnnualRate() { return annualRate; }
    public void setAnnualRate(BigDecimal annualRate) { this.annualRate = annualRate; }
}
