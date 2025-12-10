package com.coopcredit.application.port.in.loan;

import com.coopcredit.domain.model.loan.LoanRequest;

public interface ApproveLoanUseCase {
    void approveLoan(String loanId);
}
