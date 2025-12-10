package com.coopcredit.application.port.out.loan;

import com.coopcredit.domain.model.loan.LoanRequest;

import java.util.Optional;

public interface LoanRepository {
    void approveLoan(String loanId);           // aprobar préstamo
    void rejectLoan(String loanId, String reason); // rechazar préstamo
    LoanRequest save(LoanRequest loanRequest); // persistir préstamo
    Optional<LoanRequest> findById(String loanId);
}