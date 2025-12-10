package com.coopcredit.infrastructure.adapters.loan;

import com.coopcredit.application.port.out.loan.LoanRepository;
import com.coopcredit.domain.model.loan.LoanRequest;
import com.coopcredit.infrastructure.persistence.jpa.loan.LoanRepositoryJpa;
import com.coopcredit.infrastructure.persistence.jpa.loan.LoanMapper;
import com.coopcredit.infrastructure.persistence.jpa.loan.LoanRequestEntity;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Component
public class LoanRepositoryAdapter implements LoanRepository {

    private final LoanRepositoryJpa loanRepositoryJpa;
    private final LoanMapper loanMapper;

    public LoanRepositoryAdapter(LoanRepositoryJpa loanRepositoryJpa,
                                 LoanMapper loanMapper) {
        this.loanRepositoryJpa = loanRepositoryJpa;
        this.loanMapper = loanMapper;
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<LoanRequest> findById(String loanId) {
        return loanRepositoryJpa.findById(loanId)
                .map(loanMapper::toDomain);
    }

    @Override
    @Transactional
    public LoanRequest save(LoanRequest loanRequest) {
        LoanRequestEntity entity = loanMapper.toEntity(loanRequest);
        LoanRequestEntity saved = loanRepositoryJpa.save(entity);
        return loanMapper.toDomain(saved);
    }

    @Override
    @Transactional
    public void approveLoan(String loanId) {
        LoanRequestEntity entity = loanRepositoryJpa.findById(loanId)
                .orElseThrow(() -> new IllegalArgumentException("Loan not found"));
        entity.setEstado(com.coopcredit.domain.model.loan.LoanRequestStatus.APPROVED);
        loanRepositoryJpa.save(entity);
    }

    @Override
    public void rejectLoan(String loanId, String reason) {

    }
}
