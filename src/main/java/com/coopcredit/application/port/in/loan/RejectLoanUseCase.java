package com.coopcredit.application.port.in.loan;

import com.coopcredit.domain.model.loan.LoanRequest;

public interface RejectLoanUseCase {
    void rejectLoan(String loanId, String reason);  // ❌ Observa que tiene 2 parámetros
}