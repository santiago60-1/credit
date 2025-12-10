package com.coopcredit.application.service.loan;

import com.coopcredit.application.port.in.loan.ApproveLoanUseCase;
import com.coopcredit.application.port.out.loan.LoanRepository;
import com.coopcredit.domain.model.loan.LoanRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ApproveLoanUseCaseImpl implements ApproveLoanUseCase {

    private final LoanRepository loanRepository;

    public ApproveLoanUseCaseImpl(LoanRepository loanRepository) {
        this.loanRepository = loanRepository;
    }

    @Override
    @Transactional
    public void approveLoan(String loanId) {
        LoanRequest loanRequest = loanRepository.findById(loanId)
                .orElseThrow(() -> new IllegalArgumentException("Loan not found with id: " + loanId));

        loanRequest.approve(); // Cambia el estado a APPROVED
        loanRepository.save(loanRequest); // Persiste los cambios
    }
}
