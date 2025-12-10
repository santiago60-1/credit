package com.coopcredit.application.service.loan;

import com.coopcredit.application.port.in.loan.GetLoanStatusUseCase;
import com.coopcredit.application.port.out.loan.LoanRepository;
import com.coopcredit.domain.model.loan.LoanRequestStatus;
import org.springframework.stereotype.Service;

@Service
public class GetLoanStatusUseCaseImpl implements GetLoanStatusUseCase {

    private final LoanRepository loanRepository;

    public GetLoanStatusUseCaseImpl(LoanRepository loanRepository) {
        this.loanRepository = loanRepository;
    }

    @Override
    public LoanRequestStatus getStatus(String loanId) {
        return loanRepository.findById(loanId)
                .orElseThrow(() -> new IllegalArgumentException("Loan not found"))
                .getStatus();
    }
}
