package com.coopcredit.application.port.in.loan;

import com.coopcredit.domain.model.loan.LoanRequestStatus;

public interface GetLoanStatusUseCase {
    LoanRequestStatus getStatus(String loanId);
}