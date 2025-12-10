package com.coopcredit.application.service.loan;

import com.coopcredit.application.port.in.loan.RejectLoanUseCase;
import com.coopcredit.application.port.out.loan.LoanRepository;
import com.coopcredit.domain.model.loan.LoanRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class RejectLoanUseCaseImpl implements RejectLoanUseCase {

    private final LoanRepository loanRepository;

    public RejectLoanUseCaseImpl(LoanRepository loanRepository) {
        this.loanRepository = loanRepository;
    }

    @Override
    @Transactional
    public void rejectLoan(String loanId, String reason) {
        LoanRequest loanRequest = loanRepository.findById(loanId)
                .orElseThrow(() -> new IllegalArgumentException("Loan not found with id: " + loanId));

        loanRequest.reject(reason); // Cambia estado a REJECTED y agrega el motivo
        loanRepository.save(loanRequest); // Persiste los cambios
    }
}
