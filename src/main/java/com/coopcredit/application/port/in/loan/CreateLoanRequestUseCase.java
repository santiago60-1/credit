package com.coopcredit.application.port.in.loan;

import com.coopcredit.domain.model.loan.LoanRequest;

public interface CreateLoanRequestUseCase {
    LoanRequest createLoan(String memberId, double amount);
}
